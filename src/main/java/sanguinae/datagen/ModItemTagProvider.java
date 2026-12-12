package sanguinae.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.ItemTags;
import sanguinae.block.ModBlocks;
import sanguinae.item.ModItems;
import sanguinae.util.ModTags;

import java.util.concurrent.CompletableFuture;

import static com.blackgear.vanillabackport.core.data.tags.ModItemTags.SPEARS;

public class ModItemTagProvider extends FabricTagProvider.ItemTagProvider {
    public ModItemTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> completableFuture) {
        super(output, completableFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        // --- Wood & Blocks ---
        getOrCreateTagBuilder(ItemTags.PLANKS)
                .add(ModBlocks.CHARRED_PLANKS.asItem(), ModBlocks.CRIMSON_WISTERIA_PLANKS.asItem());
        getOrCreateTagBuilder(ItemTags.LOGS_THAT_BURN)
                .add(ModBlocks.CHARRED_LOG.asItem(), ModBlocks.STRIPPED_CHARRED_LOG.asItem(),
                        ModBlocks.CHARRED_WOOD.asItem(), ModBlocks.STRIPPED_CHARRED_WOOD.asItem(),
                        ModBlocks.CRIMSON_WISTERIA_LOG.asItem(), ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG.asItem(),
                        ModBlocks.CRIMSON_WISTERIA_WOOD.asItem(), ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD.asItem());
        getOrCreateTagBuilder(ModTags.Items.CHARRED_LOGS)
                .add(ModBlocks.CHARRED_LOG.asItem(), ModBlocks.CHARRED_WOOD.asItem(),
                        ModBlocks.STRIPPED_CHARRED_LOG.asItem(), ModBlocks.STRIPPED_CHARRED_WOOD.asItem());
        getOrCreateTagBuilder(ModTags.Items.CRIMSON_WISTERIA_LOGS)
                .add(ModBlocks.CRIMSON_WISTERIA_LOG.asItem(), ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG.asItem(),
                        ModBlocks.CRIMSON_WISTERIA_WOOD.asItem(), ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD.asItem());

        // --- Tool Type Tags (1.21.1) ---
        getOrCreateTagBuilder(ItemTags.SWORDS)
                .add(ModItems.DARKSTEEL_DAGGER, ModItems.VAMPYRITE_SWORD);
        getOrCreateTagBuilder(ItemTags.PICKAXES)
                .add(ModItems.DARKSTEEL_PICKAXE, ModItems.VAMPYRITE_PICKAXE);
        getOrCreateTagBuilder(ItemTags.AXES)
                .add(ModItems.DARKSTEEL_HATCHET, ModItems.VAMPYRITE_AXE);
        getOrCreateTagBuilder(ItemTags.SHOVELS)
                .add(ModItems.DARKSTEEL_SPADE, ModItems.VAMPYRITE_SHOVEL);
        getOrCreateTagBuilder(ItemTags.HOES)
                .add(ModItems.DARKSTEEL_TROWEL, ModItems.VAMPYRITE_HOE);
        getOrCreateTagBuilder(SPEARS)
                .add(ModItems.VAMPYRITE_SPEAR, ModItems.DARKSTEEL_PIKE);

        // --- Armor Type & Trim Tags ---
        getOrCreateTagBuilder(ItemTags.TRIMMABLE_ARMOR)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.DARKSTEEL_CHESTPLATE, ModItems.DARKSTEEL_LEGGINGS, ModItems.DARKSTEEL_BOOTS,
                        ModItems.VAMPYRITE_HELMET, ModItems.VAMPYRITE_CHESTPLATE, ModItems.VAMPYRITE_LEGGINGS, ModItems.VAMPYRITE_BOOTS);

        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.VAMPYRITE_HELMET);
        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR)
                .add(ModItems.DARKSTEEL_CHESTPLATE, ModItems.VAMPYRITE_CHESTPLATE);
        getOrCreateTagBuilder(ItemTags.LEG_ARMOR)
                .add(ModItems.DARKSTEEL_LEGGINGS, ModItems.VAMPYRITE_LEGGINGS);
        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR)
                .add(ModItems.DARKSTEEL_BOOTS, ModItems.VAMPYRITE_BOOTS);

        // --- Armor & Bracer Enchantable Tags ---
        getOrCreateTagBuilder(ItemTags.HEAD_ARMOR_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.VAMPYRITE_HELMET);
        getOrCreateTagBuilder(ItemTags.CHEST_ARMOR_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_CHESTPLATE, ModItems.VAMPYRITE_CHESTPLATE);
        getOrCreateTagBuilder(ItemTags.LEG_ARMOR_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_LEGGINGS, ModItems.VAMPYRITE_LEGGINGS);
        getOrCreateTagBuilder(ItemTags.FOOT_ARMOR_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_BOOTS, ModItems.VAMPYRITE_BOOTS);

        getOrCreateTagBuilder(ItemTags.ARMOR_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.DARKSTEEL_CHESTPLATE, ModItems.DARKSTEEL_LEGGINGS, ModItems.DARKSTEEL_BOOTS,
                        ModItems.VAMPYRITE_HELMET, ModItems.VAMPYRITE_CHESTPLATE, ModItems.VAMPYRITE_LEGGINGS, ModItems.VAMPYRITE_BOOTS,
                        ModItems.LEATHER_BRACERS, ModItems.CHAIN_FISHNETS, ModItems.IRON_BRACERS,
                        ModItems.GOLD_BRACERS, ModItems.DIAMOND_BRACERS, ModItems.NETHERITE_BRACERS,
                        ModItems.COPPER_BRACERS, ModItems.VAMPYRITE_BRACERS, ModItems.DARKSTEEL_BRACERS);

        getOrCreateTagBuilder(ItemTags.EQUIPPABLE_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.DARKSTEEL_CHESTPLATE, ModItems.DARKSTEEL_LEGGINGS, ModItems.DARKSTEEL_BOOTS,
                        ModItems.VAMPYRITE_HELMET, ModItems.VAMPYRITE_CHESTPLATE, ModItems.VAMPYRITE_LEGGINGS, ModItems.VAMPYRITE_BOOTS,
                        ModItems.LEATHER_BRACERS, ModItems.CHAIN_FISHNETS, ModItems.IRON_BRACERS,
                        ModItems.GOLD_BRACERS, ModItems.DIAMOND_BRACERS, ModItems.NETHERITE_BRACERS,
                        ModItems.COPPER_BRACERS, ModItems.VAMPYRITE_BRACERS, ModItems.DARKSTEEL_BRACERS);

        // --- Weapon & Spear Enchantable Tags ---
        getOrCreateTagBuilder(ItemTags.SWORD_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_DAGGER, ModItems.VAMPYRITE_SWORD);

        getOrCreateTagBuilder(ItemTags.SHARP_WEAPON_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_DAGGER, ModItems.VAMPYRITE_SWORD,
                        ModItems.DARKSTEEL_HATCHET, ModItems.VAMPYRITE_AXE,
                        ModItems.VAMPYRITE_SPEAR, ModItems.DARKSTEEL_PIKE);

        getOrCreateTagBuilder(ItemTags.WEAPON_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_DAGGER, ModItems.VAMPYRITE_SWORD,
                        ModItems.DARKSTEEL_HATCHET, ModItems.VAMPYRITE_AXE,
                        ModItems.VAMPYRITE_SPEAR, ModItems.DARKSTEEL_PIKE);

        getOrCreateTagBuilder(ItemTags.FIRE_ASPECT_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_DAGGER, ModItems.VAMPYRITE_SWORD,
                        ModItems.VAMPYRITE_SPEAR, ModItems.DARKSTEEL_PIKE);

        // --- Mining Tool Enchantable Tags ---
        getOrCreateTagBuilder(ItemTags.MINING_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_PICKAXE, ModItems.VAMPYRITE_PICKAXE,
                        ModItems.DARKSTEEL_HATCHET, ModItems.VAMPYRITE_AXE,
                        ModItems.DARKSTEEL_SPADE, ModItems.VAMPYRITE_SHOVEL,
                        ModItems.DARKSTEEL_TROWEL, ModItems.VAMPYRITE_HOE);

        getOrCreateTagBuilder(ItemTags.MINING_LOOT_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_PICKAXE, ModItems.VAMPYRITE_PICKAXE,
                        ModItems.DARKSTEEL_HATCHET, ModItems.VAMPYRITE_AXE,
                        ModItems.DARKSTEEL_SPADE, ModItems.VAMPYRITE_SHOVEL,
                        ModItems.DARKSTEEL_TROWEL, ModItems.VAMPYRITE_HOE);

        // --- Durability Enchantable (Unbreaking & Mending for all gear) ---
        getOrCreateTagBuilder(ItemTags.DURABILITY_ENCHANTABLE)
                .add(ModItems.DARKSTEEL_HELMET, ModItems.DARKSTEEL_CHESTPLATE, ModItems.DARKSTEEL_LEGGINGS, ModItems.DARKSTEEL_BOOTS,
                        ModItems.VAMPYRITE_HELMET, ModItems.VAMPYRITE_CHESTPLATE, ModItems.VAMPYRITE_LEGGINGS, ModItems.VAMPYRITE_BOOTS,
                        ModItems.LEATHER_BRACERS, ModItems.CHAIN_FISHNETS, ModItems.IRON_BRACERS,
                        ModItems.GOLD_BRACERS, ModItems.DIAMOND_BRACERS, ModItems.NETHERITE_BRACERS,
                        ModItems.COPPER_BRACERS, ModItems.VAMPYRITE_BRACERS, ModItems.DARKSTEEL_BRACERS,
                        ModItems.DARKSTEEL_DAGGER, ModItems.VAMPYRITE_SWORD,
                        ModItems.VAMPYRITE_SPEAR, ModItems.DARKSTEEL_PIKE,
                        ModItems.DARKSTEEL_PICKAXE, ModItems.VAMPYRITE_PICKAXE,
                        ModItems.DARKSTEEL_HATCHET, ModItems.VAMPYRITE_AXE,
                        ModItems.DARKSTEEL_SPADE, ModItems.VAMPYRITE_SHOVEL,
                        ModItems.DARKSTEEL_TROWEL, ModItems.VAMPYRITE_HOE);
    }
}

