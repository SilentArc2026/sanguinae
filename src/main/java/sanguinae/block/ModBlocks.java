package sanguinae.block;

import com.terraformersmc.terraform.sign.api.block.TerraformHangingSignBlock;
import com.terraformersmc.terraform.sign.api.block.TerraformSignBlock;
import com.terraformersmc.terraform.sign.api.block.TerraformWallHangingSignBlock;
import com.terraformersmc.terraform.sign.api.block.TerraformWallSignBlock;
import net.minecraft.block.*;
import net.minecraft.block.piston.PistonBehavior;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.item.PlaceableOnWaterItem;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.BlockSoundGroup;
import net.minecraft.util.Identifier;
import sanguinae.Sanguinae;
import sanguinae.block.custom.*;
import sanguinae.world.tree.ModSaplingGenerator;

public class ModBlocks {
    public static final Block DARKSTEEL_ORE = registerBlock("darksteel_ore",
            new Block(AbstractBlock.Settings.copy(Blocks.DIAMOND_ORE)));
    public static final Block DEEPSLATE_DARKSTEEL_ORE = registerBlock("deepslate_darksteel_ore",
            new Block(AbstractBlock.Settings.copy(Blocks.DIAMOND_ORE)));
    public static final Block DARKSTEEL_BLOCK = registerBlock("darksteel_block",
            new Block(AbstractBlock.Settings.copy(Blocks.NETHERITE_BLOCK)));
    public static final Block DARKSTEEL_DOOR = registerBlock("darksteel_door",
            new DoorBlock(BlockSetType.IRON, AbstractBlock.Settings.copy(Blocks.NETHERITE_BLOCK).nonOpaque()));
    public static final Block DARKSTEEL_TRAPDOOR = registerBlock("darksteel_trapdoor",
            new TrapdoorBlock(BlockSetType.IRON, AbstractBlock.Settings.copy(Blocks.IRON_TRAPDOOR)));
    public static final Block DARKSTEEL_BARS = registerBlock("darksteel_bars",
            new ModPaneBlock(AbstractBlock.Settings.copy(Blocks.IRON_BARS)));
    public static final Block DARKSTEEL_LANTERN = registerBlock("darksteel_lantern",
            new LanternBlock(AbstractBlock.Settings.copy(Blocks.LANTERN)));
    public static final Block DARKSTEEL_CHAIN = registerBlock("darksteel_chain",
            new ChainBlock(AbstractBlock.Settings.copy(Blocks.CHAIN)));
    public static final Block DARKSTEEL_SOUL_LANTERN = registerBlock("darksteel_soul_lantern",
            new LanternBlock(AbstractBlock.Settings.copy(Blocks.SOUL_LANTERN)));
    public static final Block Vampyrite_Ore = registerBlock("vampyrite_ore",
            new Block(AbstractBlock.Settings.copy(Blocks.IRON_ORE)));
    public static final Block Raw_Vampyrite_Block = registerBlock("raw_vampyrite_block",
            new Block(AbstractBlock.Settings.copy(Blocks.RAW_IRON_BLOCK)));
    public static final Block Vampyrite_Block = registerBlock("vampyrite_block",
            new Block(AbstractBlock.Settings.copy(Blocks.DIAMOND_BLOCK)));
    public static final Block Deepslate_Vampyrite_Ore = registerBlock("deepslate_vampyrite_ore",
            new Block(AbstractBlock.Settings.copy(Blocks.DEEPSLATE_IRON_ORE)));

    public static final Block CHARRED_SIGN = registerBlockWithoutBlockItem("charred_sign",
            new TerraformSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/charred"), AbstractBlock.Settings.copy(Blocks.SPRUCE_SIGN)));
    public static final Block CHARRED_WALL_SIGN = registerBlockWithoutBlockItem("charred_wall_sign",
            new TerraformWallSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/charred"), AbstractBlock.Settings.copy(Blocks.SPRUCE_WALL_SIGN)));
    public static final Block CHARRED_HANGING_SIGN = registerBlockWithoutBlockItem("charred_hanging_sign",
            new TerraformHangingSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/hanging/charred"), Identifier.of(Sanguinae.MOD_ID, "textures/gui/hanging_signs/charred"), AbstractBlock.Settings.copy(Blocks.SPRUCE_HANGING_SIGN)));
    public static final Block CHARRED_HANGING_WALL_SIGN = registerBlockWithoutBlockItem("charred_hanging_wall_sign",
            new TerraformWallHangingSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/hanging/charred"), Identifier.of(Sanguinae.MOD_ID, "textures/gui/hanging_signs/charred"), AbstractBlock.Settings.copy(Blocks.SPRUCE_WALL_HANGING_SIGN)));

    public static final Block CHARRED_PLANKS = registerBlock("charred_planks",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block CHARRED_STAIRS = registerBlock("charred_stairs",
            new StairsBlock(ModBlocks.CHARRED_PLANKS.getDefaultState(), AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block CHARRED_SLAB = registerBlock("charred_slab",
            new SlabBlock(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block CHARRED_BUTTON = registerBlock("charred_button",
            new ButtonBlock(BlockSetType.OAK, 10, AbstractBlock.Settings.copy(Blocks.OAK_BUTTON)));
    public static final Block CHARRED_PRESSURE_PLATE = registerBlock("charred_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_PRESSURE_PLATE)));
    public static final Block CHARRED_FENCE = registerBlock("charred_fence",
            new FenceBlock(AbstractBlock.Settings.copy(Blocks.OAK_FENCE)));
    public static final Block CHARRED_FENCE_GATE = registerBlock("charred_fence_gate",
            new FenceGateBlock(WoodType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_FENCE_GATE)));
    public static final Block CHARRED_DOOR = registerBlock("charred_door",
            new DoorBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_DOOR)));
    public static final Block CHARRED_TRAPDOOR = registerBlock("charred_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_TRAPDOOR)));
    public static final Block CHARRED_LOG = registerBlock("charred_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block CHARRED_WOOD = registerBlock("charred_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block STRIPPED_CHARRED_LOG = registerBlock("stripped_charred_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block STRIPPED_CHARRED_WOOD = registerBlock("stripped_charred_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block CHARRED_WART_BLOCK = registerBlock("charred_wart_block",
            new Block(AbstractBlock.Settings.copy(Blocks.WARPED_WART_BLOCK)));
    public static final Block CHARRED_FUNGUS  = registerBlock("charred_fungus",
            new SaplingBlock(ModSaplingGenerator.CHARRED, AbstractBlock.Settings.copy(Blocks.CRIMSON_FUNGUS)));
    public static final Block POTTED_CHARRED_FUNGUS = registerBlockWithoutBlockItem("potted_charred_fungus",
            new FlowerPotBlock(CHARRED_FUNGUS, AbstractBlock.Settings.copy(Blocks.POTTED_RED_MUSHROOM)));

    public static final Block CHARRED_VINES = registerBlockWithoutBlockItem("charred_vines",
            new CharredVinesBlock(AbstractBlock.Settings.copy(Blocks.CAVE_VINES)
                    .luminance(CharredVines.getLuminanceSupplier(10)) // Change 10 to 0 if they shouldn't emit light
                    .sounds(BlockSoundGroup.CAVE_VINES)));

    public static final Block CHARRED_VINES_PLANT = registerBlockWithoutBlockItem("charred_vines_plant",
            new CharredVinesPlantBlock(AbstractBlock.Settings.copy(Blocks.CAVE_VINES_PLANT)
                    .luminance(CharredVines.getLuminanceSupplier(10))
                    .sounds(BlockSoundGroup.CAVE_VINES)));

    public static final Block CRIMSON_WISTERIA_SIGN = registerBlockWithoutBlockItem("crimson_wisteria_sign",
            new TerraformSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/crimson_wisteria"), AbstractBlock.Settings.copy(Blocks.SPRUCE_SIGN)));
    public static final Block CRIMSON_WISTERIA_WALL_SIGN = registerBlockWithoutBlockItem("crimson_wisteria_wall_sign",
            new TerraformWallSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/crimson_wisteria"), AbstractBlock.Settings.copy(Blocks.SPRUCE_WALL_SIGN)));
    public static final Block CRIMSON_WISTERIA_HANGING_SIGN = registerBlockWithoutBlockItem("crimson_wisteria_hanging_sign",
            new TerraformHangingSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/hanging/crimson_wisteria"), Identifier.of(Sanguinae.MOD_ID, "textures/gui/hanging_signs/crimson_wisteria"), AbstractBlock.Settings.copy(Blocks.SPRUCE_HANGING_SIGN)));
    public static final Block CRIMSON_WISTERIA_HANGING_WALL_SIGN = registerBlockWithoutBlockItem("crimson_wisteria_hanging_wall_sign",
            new TerraformWallHangingSignBlock(Identifier.of(Sanguinae.MOD_ID, "entity/signs/hanging/crimson_wisteria"), Identifier.of(Sanguinae.MOD_ID, "textures/gui/hanging_signs/crimson_wisteria"), AbstractBlock.Settings.copy(Blocks.SPRUCE_WALL_HANGING_SIGN)));

    public static final Block CRIMSON_WISTERIA_PLANKS = registerBlock("crimson_wisteria_planks",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_PLANKS)));
    public static final Block CRIMSON_WISTERIA_STAIRS = registerBlock("crimson_wisteria_stairs",
            new StairsBlock(ModBlocks.CRIMSON_WISTERIA_PLANKS.getDefaultState(), AbstractBlock.Settings.copy(Blocks.OAK_STAIRS)));
    public static final Block CRIMSON_WISTERIA_SLAB = registerBlock("crimson_wisteria_slab",
            new SlabBlock(AbstractBlock.Settings.copy(Blocks.OAK_SLAB)));
    public static final Block CRIMSON_WISTERIA_BUTTON = registerBlock("crimson_wisteria_button",
            new ButtonBlock(BlockSetType.OAK, 10, AbstractBlock.Settings.copy(Blocks.OAK_BUTTON)));
    public static final Block CRIMSON_WISTERIA_PRESSURE_PLATE = registerBlock("crimson_wisteria_pressure_plate",
            new PressurePlateBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_PRESSURE_PLATE)));
    public static final Block CRIMSON_WISTERIA_FENCE = registerBlock("crimson_wisteria_fence",
            new FenceBlock(AbstractBlock.Settings.copy(Blocks.OAK_FENCE)));
    public static final Block CRIMSON_WISTERIA_FENCE_GATE = registerBlock("crimson_wisteria_fence_gate",
            new FenceGateBlock(WoodType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_FENCE_GATE)));
    public static final Block CRIMSON_WISTERIA_DOOR = registerBlock("crimson_wisteria_door",
            new DoorBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_DOOR)));
    public static final Block CRIMSON_WISTERIA_TRAPDOOR = registerBlock("crimson_wisteria_trapdoor",
            new TrapdoorBlock(BlockSetType.OAK, AbstractBlock.Settings.copy(Blocks.OAK_TRAPDOOR)));
    public static final Block CRIMSON_WISTERIA_LOG = registerBlock("crimson_wisteria_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_LOG)));
    public static final Block CRIMSON_WISTERIA_WOOD = registerBlock("crimson_wisteria_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.OAK_WOOD)));
    public static final Block STRIPPED_CRIMSON_WISTERIA_LOG = registerBlock("stripped_crimson_wisteria_log",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_LOG)));
    public static final Block STRIPPED_CRIMSON_WISTERIA_WOOD = registerBlock("stripped_crimson_wisteria_wood",
            new PillarBlock(AbstractBlock.Settings.copy(Blocks.STRIPPED_OAK_WOOD)));
    public static final Block CRIMSON_WISTERIA_LEAVES = registerBlock("crimson_wisteria_leaves",
            new Block(AbstractBlock.Settings.copy(Blocks.OAK_LEAVES)));
    public static final Block CRIMSON_WISTERIA_SAPLING  = registerBlock("crimson_wisteria_sapling",
            new SaplingBlock(ModSaplingGenerator.CRIMSON_WISTERIA, AbstractBlock.Settings.copy(Blocks.OAK_SAPLING)));

    public static final Block CRIMSON_WISTERIA_VINE_HEAD = registerBlockWithoutBlockItem("crimson_wisteria_vine_head",
            new ModCrimsonWisteriaVineHead(AbstractBlock.Settings.create().mapColor(MapColor.DARK_AQUA).ticksRandomly().noCollision().breakInstantly()
                    .luminance(state -> 3).sounds(BlockSoundGroup.CAVE_VINES).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block CRIMSON_WISTERIA_VINE_BODY = registerBlockWithoutBlockItem("crimson_wisteria_vine_body",
            new ModCrimsonWisteriaVineBody(AbstractBlock.Settings.create().mapColor(MapColor.DARK_AQUA).noCollision().breakInstantly()
                    .luminance(state -> 3).sounds(BlockSoundGroup.CAVE_VINES).pistonBehavior(PistonBehavior.DESTROY)));

    public static final Block GLOOMLIGHT = registerBlock("gloomlight",
            new Block(AbstractBlock.Settings.copy(Blocks.SHROOMLIGHT).luminance(state -> 15).sounds(BlockSoundGroup.SHROOMLIGHT)));

    public static final Block CHARRED_LILY_PAD = registerLilyPad("charred_lily_pad",
            new LilyPadBlock(AbstractBlock.Settings.copy(Blocks.LILY_PAD)));

    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(Sanguinae.MOD_ID, name), block);
    }
    private static Block registerBlockWithoutBlockItem(String name, Block block) {
        return Registry.register(Registries.BLOCK, Identifier.of(Sanguinae.MOD_ID, name), block);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(Sanguinae.MOD_ID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerModBlocks() {
        Sanguinae.LOGGER.info("Registering ModBlocks for " + Sanguinae.MOD_ID);
    }
    private static Block registerLilyPad(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(Sanguinae.MOD_ID, name),
                new PlaceableOnWaterItem(block, new Item.Settings()));
        return Registry.register(Registries.BLOCK, Identifier.of(Sanguinae.MOD_ID, name), block);
    }
}
