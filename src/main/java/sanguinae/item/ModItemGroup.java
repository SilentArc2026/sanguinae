package sanguinae.item;

import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import sanguinae.Sanguinae;
import sanguinae.block.ModBlocks;


public class ModItemGroup {
    public static final ItemGroup SANGUINAE_COMBAT = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Sanguinae.MOD_ID, "sanguinae_combat"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.sanguinae_combat"))
                    .icon(() -> new ItemStack(ModItems.VAMPYRITE_SWORD)).entries((displayContext, entries) -> {
                        entries.add(ModItems.VAMPYRITE_SWORD);
                        entries.add(ModItems.DARKSTEEL_DAGGER);

                        entries.add(ModItems.VAMPYRITE_HELMET);
                        entries.add(ModItems.VAMPYRITE_CHESTPLATE);
                        entries.add(ModItems.VAMPYRITE_LEGGINGS);
                        entries.add(ModItems.VAMPYRITE_BOOTS);
                        entries.add(ModItems.VAMPYRITE_BRACERS);

                        entries.add(ModItems.DARKSTEEL_HELMET);
                        entries.add(ModItems.DARKSTEEL_CHESTPLATE);
                        entries.add(ModItems.DARKSTEEL_LEGGINGS);
                        entries.add(ModItems.DARKSTEEL_BOOTS);
                        entries.add(ModItems.DARKSTEEL_BRACERS);
                    }).build());

    public static final ItemGroup SANGUINAE_TOOLS_AND_UTILITIES = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Sanguinae.MOD_ID, "sanguinae_tools_and_utilities"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.sanguinae_tools_and_utilities"))
                    .icon(() -> new ItemStack(ModItems.VAMPYRITE_PICKAXE)).entries((displayContext, entries) -> {
                        entries.add(ModItems.VAMPYRITE_SHOVEL);
                        entries.add(ModItems.VAMPYRITE_PICKAXE);
                        entries.add(ModItems.VAMPYRITE_AXE);
                        entries.add(ModItems.VAMPYRITE_HOE);
                        entries.add(ModItems.VAMPYRITE_SPEAR);

                        entries.add(ModItems.DARKSTEEL_SPADE);
                        entries.add(ModItems.DARKSTEEL_PICKAXE);
                        entries.add(ModItems.DARKSTEEL_HATCHET);
                        entries.add(ModItems.DARKSTEEL_TROWEL);
                        entries.add(ModItems.DARKSTEEL_PIKE);

                        entries.add(ModItems.DARKSTEEL_HORSE_ARMOR);

                        entries.add(ModItems.CHARRED_BOAT);
                        entries.add(ModItems.CHARRED_CHEST_BOAT);

                        entries.add(ModItems.CRIMSON_WISTERIA_BOAT);
                        entries.add(ModItems.CRIMSON_WISTERIA_CHEST_BOAT);
                    }).build());

    public static final ItemGroup SANGUINAE_RESOURCES = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Sanguinae.MOD_ID, "sanguinae_resources"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.sanguinae_resources"))
                    .icon(() -> new ItemStack(ModItems.VAMPYRITE_INGOT)).entries((displayContext, entries) -> {
                        entries.add(ModItems.RAW_VAMPYRITE);
                        entries.add(ModItems.VAMPYRITE_INGOT);
                        entries.add(ModBlocks.Vampyrite_Block);
                        entries.add(ModItems.DARKSTEEL_INGOT);
                        entries.add(ModItems.DARKSTEEL_NUGGET);
                        entries.add(ModBlocks.DARKSTEEL_BLOCK);
                    }).build());
    public static final ItemGroup SANGUINAE_FUNCTIONAL_BLOCKS = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Sanguinae.MOD_ID, "sanguinae_functional_blocks"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.sanguinae_functional_blocks"))
                    .icon(() -> new ItemStack(ModBlocks.CHARRED_SIGN)).entries((displayContext, entries) -> {
                        entries.add(ModBlocks.CHARRED_STAIRS);
                        entries.add(ModBlocks.CHARRED_SLAB);
                        entries.add(ModBlocks.CHARRED_BUTTON);
                        entries.add(ModBlocks.CHARRED_PRESSURE_PLATE);
                        entries.add(ModBlocks.CHARRED_FENCE);
                        entries.add(ModBlocks.CHARRED_FENCE_GATE);
                        entries.add(ModBlocks.CHARRED_DOOR);
                        entries.add(ModBlocks.CHARRED_TRAPDOOR);
                        entries.add(ModBlocks.CHARRED_SIGN);
                        entries.add(ModBlocks.CHARRED_HANGING_SIGN);

                        entries.add(ModBlocks.CRIMSON_WISTERIA_STAIRS);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_SLAB);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_BUTTON);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_PRESSURE_PLATE);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_FENCE);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_FENCE_GATE);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_DOOR);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_TRAPDOOR);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_SIGN);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_HANGING_SIGN);

                        entries.add(ModBlocks.DARKSTEEL_DOOR);
                        entries.add(ModBlocks.DARKSTEEL_TRAPDOOR);
                        entries.add(ModBlocks.DARKSTEEL_BARS);
                        entries.add(ModBlocks.DARKSTEEL_LANTERN);
                        entries.add(ModBlocks.DARKSTEEL_SOUL_LANTERN);
                        entries.add(ModBlocks.DARKSTEEL_CHAIN);
                    }).build());
    public static final ItemGroup SANGUINAE_NATURE = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(Sanguinae.MOD_ID, "sanguinae_nature"),
            FabricItemGroup.builder().displayName(Text.translatable("itemgroup.sanguinae_nature"))
                    .icon(() -> new ItemStack(ModBlocks.CHARRED_FUNGUS)).entries((displayContext, entries) -> {
                        entries.add(ModItems.GLOOM_BERRIES);
                        entries.add(ModBlocks.CHARRED_FUNGUS);
                        entries.add(ModBlocks.CHARRED_WART_BLOCK);
                        entries.add(ModBlocks.GLOOMLIGHT);
                        entries.add(ModBlocks.CHARRED_LOG);
                        entries.add(ModBlocks.CHARRED_WOOD);
                        entries.add(ModBlocks.STRIPPED_CHARRED_LOG);
                        entries.add(ModBlocks.STRIPPED_CHARRED_WOOD);
                        entries.add(ModBlocks.CHARRED_PLANKS);

                        entries.add(ModItems.CRIMSON_WISTERIA_FLOWER);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_SAPLING);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_LEAVES);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_LOG);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_WOOD);
                        entries.add(ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG);
                        entries.add(ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD);
                        entries.add(ModBlocks.CRIMSON_WISTERIA_PLANKS);

                        entries.add(ModBlocks.Vampyrite_Ore);
                        entries.add(ModBlocks.Deepslate_Vampyrite_Ore);
                        entries.add(ModBlocks.Raw_Vampyrite_Block);
                        entries.add(ModBlocks.DARKSTEEL_ORE);
                        entries.add(ModBlocks.DEEPSLATE_DARKSTEEL_ORE);
                    }).build());


                        public static void registerItemGroups() {
    }
}
