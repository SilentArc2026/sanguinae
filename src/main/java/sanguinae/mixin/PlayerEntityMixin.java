package sanguinae.mixin;

import com.google.common.collect.ImmutableMultimap;
import com.google.common.collect.Multimap;
import sanguinae.item.custom.BracerItem;
import sanguinae.util.BracerHolder;
import net.minecraft.component.EnchantmentEffectComponentTypes;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.*;
import net.minecraft.entity.attribute.EntityAttribute;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.data.DataTracker;
import net.minecraft.entity.data.TrackedData;
import net.minecraft.entity.data.TrackedDataHandlerRegistry;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtElement;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.DamageTypeTags;
import net.minecraft.world.GameRules;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.entity.damage.DamageSource;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin extends LivingEntity implements BracerHolder {

    @Unique
    private static final TrackedData<ItemStack> SYNCED_BRACER =
            DataTracker.registerData(PlayerEntityMixin.class, TrackedDataHandlerRegistry.ITEM_STACK);

    @Unique
    private ItemStack lastEquippedBracer = ItemStack.EMPTY;

    @Unique
    private final SimpleInventory sanguinae$bracerInventory = new SimpleInventory(1) {
        @Override
        public int getMaxCountPerStack() {
            return 1;
        }

        @Override
        public void markDirty() {
            super.markDirty();
            if (!getWorld().isClient) {
                dataTracker.set(SYNCED_BRACER, this.getStack(0).copy());
            }
        }
    };

    protected PlayerEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    @Inject(method = "initDataTracker", at = @At("TAIL"))
    private void initBracerTracker(DataTracker.Builder builder, CallbackInfo ci) {
        builder.add(SYNCED_BRACER, ItemStack.EMPTY);
    }

    @Override
    public SimpleInventory sanguinae$getBracerInventory() {
        if (this.getWorld().isClient) {
            ItemStack synced = this.dataTracker.get(SYNCED_BRACER);
            if (!ItemStack.areEqual(this.sanguinae$bracerInventory.getStack(0), synced)) {
                this.sanguinae$bracerInventory.setStack(0, synced.copy());
            }
        }
        return this.sanguinae$bracerInventory;
    }



    @Inject(method = "tick", at = @At("TAIL"))
    private void updateBracerAttributes(CallbackInfo ci) {
        if (!this.getWorld().isClient) {
            ItemStack current = this.sanguinae$bracerInventory.getStack(0);
            if (!ItemStack.areEqual(current, this.lastEquippedBracer)) {
                if (this.lastEquippedBracer.getItem() instanceof BracerItem oldBracer) {
                    this.getAttributes().removeModifiers(toMultimap(oldBracer.getAttributeModifiers()));
                }
                if (current.getItem() instanceof BracerItem newBracer) {
                    this.getAttributes().addTemporaryModifiers(toMultimap(newBracer.getAttributeModifiers()));
                }
                this.lastEquippedBracer = current.copy();
                this.dataTracker.set(SYNCED_BRACER, current.copy());
            }
        }
    }

    @Unique
    private static Multimap<RegistryEntry<EntityAttribute>, EntityAttributeModifier> toMultimap(AttributeModifiersComponent component) {
        ImmutableMultimap.Builder<RegistryEntry<EntityAttribute>, EntityAttributeModifier> builder = ImmutableMultimap.builder();
        for (AttributeModifiersComponent.Entry entry : component.modifiers()) {
            builder.put(entry.attribute(), entry.modifier());
        }
        return builder.build();
    }

    @Inject(method = "dropInventory", at = @At("TAIL"))
    private void dropBracerOnDeath(CallbackInfo ci) {
        if (!this.getWorld().getGameRules().getBoolean(GameRules.KEEP_INVENTORY)) {
            ItemStack stack = this.sanguinae$bracerInventory.getStack(0);
            if (!stack.isEmpty()) {
                if (!EnchantmentHelper.hasAnyEnchantmentsWith(stack, EnchantmentEffectComponentTypes.PREVENT_EQUIPMENT_DROP)) {
                    ((PlayerEntity) (Object) this).dropItem(stack, true, false);
                }
                this.sanguinae$bracerInventory.setStack(0, ItemStack.EMPTY);
            }
        }
    }

    @Inject(method = "writeCustomDataToNbt", at = @At("TAIL"))
    private void writeBracerNbt(NbtCompound nbt, CallbackInfo ci) {
        ItemStack stack = this.sanguinae$bracerInventory.getStack(0);
        if (!stack.isEmpty()) {
            nbt.put("CrimsonMoonBracer", stack.encode(this.getRegistryManager()));
        }
    }

    @Inject(method = "readCustomDataFromNbt", at = @At("TAIL"))
    private void readBracerNbt(NbtCompound nbt, CallbackInfo ci) {
        if (nbt.contains("CrimsonMoonBracer", NbtElement.COMPOUND_TYPE)) {
            ItemStack loaded = ItemStack.fromNbt(this.getRegistryManager(), nbt.getCompound("CrimsonMoonBracer")).orElse(ItemStack.EMPTY);
            this.sanguinae$bracerInventory.setStack(0, loaded);
            if (!this.getWorld().isClient) {
                this.dataTracker.set(SYNCED_BRACER, loaded.copy());
            }
        } else {
            this.sanguinae$bracerInventory.setStack(0, ItemStack.EMPTY);
        }
    }

    @Inject(method = "damageArmor", at = @At("TAIL"))
    private void damageBracerOnHit(DamageSource source, float amount, CallbackInfo ci) {
        ItemStack stack = this.sanguinae$bracerInventory.getStack(0);
        if (!stack.isEmpty() && stack.getItem() instanceof BracerItem) {
            int damage = (int) Math.max(1.0F, amount / 4.0F);
            // In damageBracerOnHit & triggerBracerThorns:
            stack.damage(damage, (LivingEntity) (Object) this, EquipmentSlot.CHEST);


        }
    }

    // 2. Guarantee +2 Melee Attack Damage on every melee swing
    @ModifyVariable(method = "attack", at = @At(value = "STORE", ordinal = 0), ordinal = 0)
    private float addBracerMeleeDamage(float baseDamage) {
        ItemStack stack = this.sanguinae$bracerInventory.getStack(0);
        if (!stack.isEmpty() && stack.getItem() instanceof BracerItem) {
            return baseDamage + 2.0F;
        }
        return baseDamage;
    }

    @Override
    protected float modifyAppliedDamage(DamageSource source, float amount) {
        float modified = super.modifyAppliedDamage(source, amount);
        ItemStack bracer = this.sanguinae$bracerInventory.getStack(0);
        if (!bracer.isEmpty() && !source.isIn(DamageTypeTags.BYPASSES_ENCHANTMENTS)) {
            var protectionEntry = this.getRegistryManager()
                    .getWrapperOrThrow(RegistryKeys.ENCHANTMENT)
                    .getOrThrow(Enchantments.PROTECTION);
            int protLevel = EnchantmentHelper.getLevel(protectionEntry, bracer);
            if (protLevel > 0) {
                modified = DamageUtil.getInflictedDamage(modified, protLevel);
            }
        }
        return modified;
    }


    @Inject(method = "damage", at = @At("RETURN"))
    private void triggerBracerThorns(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValue() && !this.getWorld().isClient) {
            ItemStack bracer = this.sanguinae$bracerInventory.getStack(0);
            var thornsEntry = this.getRegistryManager()
                    .getWrapperOrThrow(RegistryKeys.ENCHANTMENT)
                    .getOrThrow(Enchantments.THORNS);
            int thornsLevel = EnchantmentHelper.getLevel(thornsEntry, bracer);
            Entity attacker = source.getAttacker();
            if (thornsLevel > 0 && attacker != null && this.random.nextFloat() < thornsLevel * 0.15F) {
                float thornsDamage = thornsLevel > 10 ? thornsLevel - 10 : 1 + this.random.nextInt(4);
                attacker.damage(this.getDamageSources().thorns(this), thornsDamage);
                bracer.damage(2, (LivingEntity) (Object) this, EquipmentSlot.CHEST);
            }
        }
    }




    @Inject(method = "addExperience", at = @At("HEAD"), cancellable = true)
    private void mendEquippedBracer(int experience, CallbackInfo ci) {
        ItemStack bracer = this.sanguinae$bracerInventory.getStack(0);
        if (!bracer.isEmpty() && bracer.isDamaged() && experience > 0) {
            var mendingEntry = this.getRegistryManager()
                    .getWrapperOrThrow(RegistryKeys.ENCHANTMENT)
                    .getOrThrow(Enchantments.MENDING);
            if (EnchantmentHelper.getLevel(mendingEntry, bracer) > 0) {
                int repairAmount = Math.min(experience * 2, bracer.getDamage());
                bracer.setDamage(bracer.getDamage() - repairAmount);
                int leftoverXp = experience - (repairAmount / 2);
                if (leftoverXp <= 0) {
                    ci.cancel();
                }
            }
        }
    }


}