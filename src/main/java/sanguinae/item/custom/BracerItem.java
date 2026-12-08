package sanguinae.item.custom;

import sanguinae.Sanguinae;
import sanguinae.util.BracerHolder;
import net.minecraft.component.type.AttributeModifierSlot;
import net.minecraft.component.type.AttributeModifiersComponent;
import net.minecraft.entity.attribute.EntityAttributeModifier;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.ArmorMaterial;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.tooltip.TooltipType;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.stat.Stats;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.Hand;
import net.minecraft.util.Identifier;
import net.minecraft.util.TypedActionResult;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BracerItem extends Item implements BracerItemInterface {
    private static final Identifier BRACER_ARMOR_ID = Identifier.of(Sanguinae.MOD_ID, "bracer_armor");
    private static final Identifier BRACER_TOUGHNESS_ID = Identifier.of(Sanguinae.MOD_ID, "bracer_toughness");
    private static final Identifier BRACER_KNOCKBACK_ID = Identifier.of(Sanguinae.MOD_ID, "bracer_knockback_resistance");

    private final RegistryEntry<ArmorMaterial> material;
    private final int protection;
    private final float toughness;
    private final AttributeModifiersComponent attributeModifiers;

    public BracerItem(RegistryEntry<ArmorMaterial> material, int protection, float toughness, Settings settings, int durabilityMultiplier) {
        super(settings.maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(durabilityMultiplier)));
        this.material = material;
        this.protection = protection;
        this.toughness = toughness;

        AttributeModifiersComponent.Builder builder = AttributeModifiersComponent.builder();
        builder.add(
                EntityAttributes.GENERIC_ARMOR,
                new EntityAttributeModifier(BRACER_ARMOR_ID, this.protection, EntityAttributeModifier.Operation.ADD_VALUE),
                AttributeModifierSlot.CHEST
        );
        if (this.toughness > 0) {
            builder.add(
                    EntityAttributes.GENERIC_ARMOR_TOUGHNESS,
                    new EntityAttributeModifier(BRACER_TOUGHNESS_ID, this.toughness, EntityAttributeModifier.Operation.ADD_VALUE),
                    AttributeModifierSlot.CHEST
            );
        }
        if (material.value().knockbackResistance() > 0) {
            builder.add(
                    EntityAttributes.GENERIC_KNOCKBACK_RESISTANCE,
                    new EntityAttributeModifier(BRACER_KNOCKBACK_ID, material.value().knockbackResistance(), EntityAttributeModifier.Operation.ADD_VALUE),
                    AttributeModifierSlot.CHEST
            );
        }
        this.attributeModifiers = builder.build();
    }

    public BracerItem(ArmorMaterial value, int protection, int toughness, Settings settings, RegistryEntry<ArmorMaterial> material, int protection1, float toughness1, AttributeModifiersComponent attributeModifiers) {
        super(settings);
        this.material = material;
        this.protection = protection1;
        this.toughness = toughness1;
        this.attributeModifiers = attributeModifiers;
    }

    // --- Enchantability & Anvil Repair ---
    @Override
    public boolean isEnchantable(ItemStack stack) {
        return true;
    }

    @Override
    public int getEnchantability() {
        return this.material.value().enchantability();
    }

    @Override
    public boolean canRepair(ItemStack stack, ItemStack ingredient) {
        return this.material.value().repairIngredient().get().test(ingredient);
    }

    // --- Right-Click Equip ---
    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand) {
        ItemStack handStack = user.getStackInHand(hand);
        BracerHolder holder = (BracerHolder) user;
        ItemStack equippedStack = holder.sanguinae$getEquippedBracer();

        if (!world.isClient) {
            holder.sanguinae$setEquippedBracer(handStack.copy());
            user.setStackInHand(hand, equippedStack.isEmpty() ? ItemStack.EMPTY : equippedStack);
        }
        user.playSound(this.material.value().equipSound().value(), 1.0F, 1.0F);
        user.incrementStat(Stats.USED.getOrCreateStat(this));
        return TypedActionResult.success(user.getStackInHand(hand), world.isClient());
    }

    @Override
    public void appendTooltip(ItemStack stack, TooltipContext context, List<Text> tooltip, TooltipType type) {
        tooltip.add(Text.translatable("item.modifiers.chest").formatted(Formatting.GRAY));
        tooltip.add(Text.literal(" +" + this.protection + " Armor").formatted(Formatting.BLUE));
        tooltip.add(Text.literal(" +2 Attack Damage").formatted(Formatting.BLUE));
        if (this.toughness > 0) {
            tooltip.add(Text.literal(" +" + (int) this.toughness + " Armor Toughness").formatted(Formatting.BLUE));
        }
        super.appendTooltip(stack, context, tooltip, type);
    }

    public RegistryEntry<ArmorMaterial> getMaterial() { return this.material; }
    public int getProtection() { return this.protection; }
    public float getToughness() { return this.toughness; }

    @Override
    public AttributeModifiersComponent getAttributeModifiers() { return this.attributeModifiers; }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {

    }
}
