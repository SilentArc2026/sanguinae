package sanguinae.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricModelProvider;
import net.minecraft.block.Block;
import net.minecraft.data.client.*;
import net.minecraft.item.ArmorItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.state.property.Properties;
import net.minecraft.util.Identifier;
import sanguinae.block.ModBlocks;
import sanguinae.item.ModItems;

import java.util.Optional;

public class ModModelProvider extends FabricModelProvider {
    public static final Model SPEAR_IN_HAND = new Model(
            Optional.of(Identifier.ofVanilla("item/spear_in_hand")),
            Optional.empty(),
            TextureKey.LAYER0
    );
    private static final TextureKey LANTERN_KEY = TextureKey.of("lantern");

    private static final Model CUSTOM_LANTERN_TEMPLATE = new Model(
            Optional.of(Identifier.of("minecraft", "block/template_lantern")),
            Optional.empty(),
            LANTERN_KEY
    );

    private static final Model CUSTOM_HANGING_LANTERN_TEMPLATE = new Model(
            Optional.of(Identifier.of("minecraft", "block/template_hanging_lantern")),
            Optional.of("_hanging"),
            LANTERN_KEY
    );
    private static final Model LILY_PAD_TEMPLATE = new Model(
            Optional.of(Identifier.of("minecraft", "block/lily_pad")), Optional.empty(), TextureKey.TEXTURE);
    public ModModelProvider(FabricDataOutput output) {
        super(output);
    }

    @Override
    public void generateBlockStateModels(BlockStateModelGenerator blockStateModelGenerator) {
        Model chainModel = new Model(
                Optional.of(Identifier.of("minecraft", "block/chain")),
                Optional.empty(),
                TextureKey.ALL,
                TextureKey.PARTICLE
        );

        TextureMap chainTextures = new TextureMap()
                .put(TextureKey.ALL, TextureMap.getId(ModBlocks.DARKSTEEL_CHAIN))
                .put(TextureKey.PARTICLE, TextureMap.getId(ModBlocks.DARKSTEEL_CHAIN));

        Identifier chainModelId = chainModel.upload(ModBlocks.DARKSTEEL_CHAIN, chainTextures, blockStateModelGenerator.modelCollector);
        blockStateModelGenerator.registerAxisRotated(ModBlocks.DARKSTEEL_CHAIN, chainModelId);

        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DARKSTEEL_BLOCK);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Raw_Vampyrite_Block);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Vampyrite_Block);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Vampyrite_Ore);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.Deepslate_Vampyrite_Ore);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.GLOOMLIGHT);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DARKSTEEL_ORE);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.DEEPSLATE_DARKSTEEL_ORE);
        blockStateModelGenerator.registerDoor(ModBlocks.DARKSTEEL_DOOR);
        blockStateModelGenerator.registerTrapdoor(ModBlocks.DARKSTEEL_TRAPDOOR);
        registerIronBars(blockStateModelGenerator, ModBlocks.DARKSTEEL_BARS);
        registerCustomLantern(blockStateModelGenerator, ModBlocks.DARKSTEEL_LANTERN);
        registerCustomLantern(blockStateModelGenerator, ModBlocks.DARKSTEEL_SOUL_LANTERN);

        // Charred Wood Set (Planks, Stairs, Slab, Button, Pressure Plate, Fence, Fence Gate)
        BlockStateModelGenerator.BlockTexturePool charredPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.CHARRED_PLANKS);
        charredPool.stairs(ModBlocks.CHARRED_STAIRS);
        charredPool.slab(ModBlocks.CHARRED_SLAB);
        charredPool.button(ModBlocks.CHARRED_BUTTON);
        charredPool.pressurePlate(ModBlocks.CHARRED_PRESSURE_PLATE);
        charredPool.fence(ModBlocks.CHARRED_FENCE);
        charredPool.fenceGate(ModBlocks.CHARRED_FENCE_GATE);
        blockStateModelGenerator.registerLog(ModBlocks.CHARRED_LOG).log(ModBlocks.CHARRED_LOG).wood(ModBlocks.CHARRED_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.STRIPPED_CHARRED_LOG).log(ModBlocks.STRIPPED_CHARRED_LOG).wood(ModBlocks.STRIPPED_CHARRED_WOOD);
        blockStateModelGenerator.registerDoor(ModBlocks.CHARRED_DOOR);
        blockStateModelGenerator.registerTrapdoor(ModBlocks.CHARRED_TRAPDOOR);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CHARRED_WART_BLOCK);
        blockStateModelGenerator.registerFlowerPotPlant(ModBlocks.CHARRED_FUNGUS, ModBlocks.POTTED_CHARRED_FUNGUS, BlockStateModelGenerator.TintType.NOT_TINTED);
        Identifier signModelId = Models.PARTICLE.upload(
                ModBlocks.CHARRED_SIGN,
                TextureMap.particle(ModBlocks.CHARRED_PLANKS),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CHARRED_SIGN, signModelId)
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CHARRED_WALL_SIGN, signModelId)
        );
        Identifier hangingSignModelId = Models.PARTICLE.upload(
                ModBlocks.CHARRED_HANGING_SIGN,
                TextureMap.particle(ModBlocks.STRIPPED_CHARRED_LOG),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CHARRED_HANGING_SIGN, hangingSignModelId)
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CHARRED_HANGING_WALL_SIGN, hangingSignModelId)
        );
        Identifier lilyPadModelId = LILY_PAD_TEMPLATE.upload(
                ModBlocks.CHARRED_LILY_PAD,
                TextureMap.texture(ModBlocks.CHARRED_LILY_PAD),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CHARRED_LILY_PAD, lilyPadModelId)
        );
        registerCaveVines(blockStateModelGenerator, ModBlocks.CHARRED_VINES, ModBlocks.CHARRED_VINES_PLANT);

        // Crimson Wisteria Wood Set (Planks, Stairs, Slab, Button, Pressure Plate, Fence, Fence Gate)
        BlockStateModelGenerator.BlockTexturePool crimsonWisteriaPool = blockStateModelGenerator.registerCubeAllModelTexturePool(ModBlocks.CRIMSON_WISTERIA_PLANKS);
        crimsonWisteriaPool.stairs(ModBlocks.CRIMSON_WISTERIA_STAIRS);
        crimsonWisteriaPool.slab(ModBlocks.CRIMSON_WISTERIA_SLAB);
        crimsonWisteriaPool.button(ModBlocks.CRIMSON_WISTERIA_BUTTON);
        crimsonWisteriaPool.pressurePlate(ModBlocks.CRIMSON_WISTERIA_PRESSURE_PLATE);
        crimsonWisteriaPool.fence(ModBlocks.CRIMSON_WISTERIA_FENCE);
        crimsonWisteriaPool.fenceGate(ModBlocks.CRIMSON_WISTERIA_FENCE_GATE);
        blockStateModelGenerator.registerLog(ModBlocks.CRIMSON_WISTERIA_LOG).log(ModBlocks.CRIMSON_WISTERIA_LOG).wood(ModBlocks.CRIMSON_WISTERIA_WOOD);
        blockStateModelGenerator.registerLog(ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG).log(ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG).wood(ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD);
        blockStateModelGenerator.registerDoor(ModBlocks.CRIMSON_WISTERIA_DOOR);
        blockStateModelGenerator.registerTrapdoor(ModBlocks.CRIMSON_WISTERIA_TRAPDOOR);
        blockStateModelGenerator.registerSimpleCubeAll(ModBlocks.CRIMSON_WISTERIA_LEAVES);
        Identifier crimsonWisteriaSignModelId = Models.PARTICLE.upload(
                ModBlocks.CRIMSON_WISTERIA_SIGN,
                TextureMap.particle(ModBlocks.CRIMSON_WISTERIA_PLANKS),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CRIMSON_WISTERIA_SIGN, crimsonWisteriaSignModelId)
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CRIMSON_WISTERIA_WALL_SIGN, crimsonWisteriaSignModelId)
        );
        Identifier crimsonWisteriaHangingSignModelId = Models.PARTICLE.upload(
                ModBlocks.CRIMSON_WISTERIA_HANGING_SIGN,
                TextureMap.particle(ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CRIMSON_WISTERIA_HANGING_SIGN, crimsonWisteriaHangingSignModelId)
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CRIMSON_WISTERIA_HANGING_WALL_SIGN, crimsonWisteriaHangingSignModelId)
        );

        Identifier vineHeadModel = Models.CROSS.upload(
                ModBlocks.CRIMSON_WISTERIA_VINE_HEAD,
                TextureMap.cross(ModBlocks.CRIMSON_WISTERIA_VINE_HEAD),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CRIMSON_WISTERIA_VINE_HEAD, vineHeadModel)
        );
        Identifier vineBodyModel = Models.CROSS.upload(
                ModBlocks.CRIMSON_WISTERIA_VINE_BODY,
                TextureMap.cross(ModBlocks.CRIMSON_WISTERIA_VINE_BODY),
                blockStateModelGenerator.modelCollector
        );
        blockStateModelGenerator.blockStateCollector.accept(
                BlockStateModelGenerator.createSingletonBlockState(ModBlocks.CRIMSON_WISTERIA_VINE_BODY, vineBodyModel)
        );


        blockStateModelGenerator.registerTintableCross(ModBlocks.CRIMSON_WISTERIA_SAPLING, BlockStateModelGenerator.TintType.NOT_TINTED);




    }
    private static final TextureKey BARS = TextureKey.of("bars");

    private void registerIronBars(BlockStateModelGenerator generator, Block barsBlock) {
        Identifier texture = TextureMap.getId(barsBlock);
        TextureMap textures = new TextureMap()
                .put(BARS, texture)
                .put(TextureKey.EDGE, texture)
                .put(TextureKey.PARTICLE, texture);

        Identifier postEnds = createBarsModel(generator, barsBlock, "_post_ends", "iron_bars_post_ends", textures);
        Identifier post = createBarsModel(generator, barsBlock, "_post", "iron_bars_post", textures);
        Identifier cap = createBarsModel(generator, barsBlock, "_cap", "iron_bars_cap", textures);
        Identifier capAlt = createBarsModel(generator, barsBlock, "_cap_alt", "iron_bars_cap_alt", textures);
        Identifier side = createBarsModel(generator, barsBlock, "_side", "iron_bars_side", textures);
        Identifier sideAlt = createBarsModel(generator, barsBlock, "_side_alt", "iron_bars_side_alt", textures);

        generator.blockStateCollector.accept(MultipartBlockStateSupplier.create(barsBlock)
                .with(BlockStateVariant.create().put(VariantSettings.MODEL, postEnds))
                .with(When.create().set(Properties.NORTH, false).set(Properties.EAST, false).set(Properties.SOUTH, false).set(Properties.WEST, false),
                        BlockStateVariant.create().put(VariantSettings.MODEL, post))
                .with(When.create().set(Properties.NORTH, true).set(Properties.EAST, false).set(Properties.SOUTH, false).set(Properties.WEST, false),
                        BlockStateVariant.create().put(VariantSettings.MODEL, cap))
                .with(When.create().set(Properties.NORTH, false).set(Properties.EAST, true).set(Properties.SOUTH, false).set(Properties.WEST, false),
                        BlockStateVariant.create().put(VariantSettings.MODEL, cap).put(VariantSettings.Y, VariantSettings.Rotation.R90))
                .with(When.create().set(Properties.NORTH, false).set(Properties.EAST, false).set(Properties.SOUTH, true).set(Properties.WEST, false),
                        BlockStateVariant.create().put(VariantSettings.MODEL, capAlt))
                .with(When.create().set(Properties.NORTH, false).set(Properties.EAST, false).set(Properties.SOUTH, false).set(Properties.WEST, true),
                        BlockStateVariant.create().put(VariantSettings.MODEL, capAlt).put(VariantSettings.Y, VariantSettings.Rotation.R90))
                .with(When.create().set(Properties.NORTH, true),
                        BlockStateVariant.create().put(VariantSettings.MODEL, side))
                .with(When.create().set(Properties.EAST, true),
                        BlockStateVariant.create().put(VariantSettings.MODEL, side).put(VariantSettings.Y, VariantSettings.Rotation.R90))
                .with(When.create().set(Properties.SOUTH, true),
                        BlockStateVariant.create().put(VariantSettings.MODEL, sideAlt))
                .with(When.create().set(Properties.WEST, true),
                        BlockStateVariant.create().put(VariantSettings.MODEL, sideAlt).put(VariantSettings.Y, VariantSettings.Rotation.R90)));
    }

    private Identifier createBarsModel(BlockStateModelGenerator generator, Block block, String suffix, String vanillaParent, TextureMap textures) {
        Model template = new Model(Optional.of(Identifier.of("minecraft", "block/" + vanillaParent)), Optional.of(suffix), BARS, TextureKey.EDGE, TextureKey.PARTICLE);
        return template.upload(block, suffix, textures, generator.modelCollector);
    }
    private void registerCustomLantern(BlockStateModelGenerator generator, Block lanternBlock) {
        TextureMap textureMap = new TextureMap().put(LANTERN_KEY, TextureMap.getId(lanternBlock));

        Identifier standingModel = CUSTOM_LANTERN_TEMPLATE.upload(lanternBlock, textureMap, generator.modelCollector);
        Identifier hangingModel = CUSTOM_HANGING_LANTERN_TEMPLATE.upload(lanternBlock, textureMap, generator.modelCollector);

        generator.blockStateCollector.accept(VariantsBlockStateSupplier.create(lanternBlock)
                .coordinate(BlockStateVariantMap.create(Properties.HANGING)
                        .register(false, BlockStateVariant.create().put(VariantSettings.MODEL, standingModel))
                        .register(true, BlockStateVariant.create().put(VariantSettings.MODEL, hangingModel))));
    }

    @Override
    public void generateItemModels(ItemModelGenerator itemModelGenerator) {
        itemModelGenerator.register(ModBlocks.DARKSTEEL_BARS.asItem(), Models.GENERATED);
        itemModelGenerator.register(ModBlocks.DARKSTEEL_LANTERN.asItem(), Models.GENERATED);
        itemModelGenerator.register(ModBlocks.DARKSTEEL_SOUL_LANTERN.asItem(), Models.GENERATED);
        itemModelGenerator.register(ModBlocks.DARKSTEEL_CHAIN.asItem(), Models.GENERATED);
        itemModelGenerator.register(ModItems.VAMPYRITE_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.RAW_VAMPYRITE, Models.GENERATED);
        itemModelGenerator.register(ModItems.VAMPYRITE_SWORD, Models.HANDHELD);
        itemModelGenerator.register(ModItems.VAMPYRITE_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.VAMPYRITE_AXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.VAMPYRITE_SHOVEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.VAMPYRITE_HOE, Models.HANDHELD);
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.VAMPYRITE_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.VAMPYRITE_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.VAMPYRITE_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.VAMPYRITE_BOOTS));
        itemModelGenerator.register(ModItems.VAMPYRITE_BRACERS, Models.GENERATED);
        registerSpear(itemModelGenerator, ModItems.VAMPYRITE_SPEAR);
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.DARKSTEEL_HELMET));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.DARKSTEEL_CHESTPLATE));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.DARKSTEEL_LEGGINGS));
        itemModelGenerator.registerArmor(((ArmorItem) ModItems.DARKSTEEL_BOOTS));
        itemModelGenerator.register(ModItems.DARKSTEEL_INGOT, Models.GENERATED);
        itemModelGenerator.register(ModItems.DARKSTEEL_DAGGER, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DARKSTEEL_HATCHET, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DARKSTEEL_PICKAXE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DARKSTEEL_SPADE, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DARKSTEEL_TROWEL, Models.HANDHELD);
        itemModelGenerator.register(ModItems.DARKSTEEL_NUGGET, Models.GENERATED);
        itemModelGenerator.register(ModItems.DARKSTEEL_HORSE_ARMOR, Models.GENERATED);
        itemModelGenerator.register(ModItems.DARKSTEEL_BRACERS, Models.GENERATED);
        registerSpear(itemModelGenerator, ModItems.DARKSTEEL_PIKE);

        // Boats & Berries
        itemModelGenerator.register(ModItems.CHARRED_BOAT, Models.GENERATED);
        itemModelGenerator.register(ModItems.CHARRED_CHEST_BOAT, Models.GENERATED);
        itemModelGenerator.register(ModItems.CRIMSON_WISTERIA_BOAT, Models.GENERATED);
        itemModelGenerator.register(ModItems.CRIMSON_WISTERIA_CHEST_BOAT, Models.GENERATED);
        itemModelGenerator.register(ModItems.GLOOM_BERRIES, Models.GENERATED);

        // Bracers & Chain Fishnets
        itemModelGenerator.register(ModItems.LEATHER_BRACERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.COPPER_BRACERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.IRON_BRACERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.GOLD_BRACERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.DIAMOND_BRACERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.NETHERITE_BRACERS, Models.GENERATED);
        itemModelGenerator.register(ModItems.CHAIN_FISHNETS, Models.GENERATED);

        // Lily Pad item (flat 2D texture like vanilla lily pad)
        itemModelGenerator.register(ModBlocks.CHARRED_LILY_PAD.asItem(), Models.GENERATED);

        itemModelGenerator.register(ModItems.CHARRED_SIGN, Models.GENERATED);
        itemModelGenerator.register(ModItems.CHARRED_HANGING_SIGN, Models.GENERATED);
        itemModelGenerator.register(ModItems.CRIMSON_WISTERIA_SIGN, Models.GENERATED);
        itemModelGenerator.register(ModItems.CRIMSON_WISTERIA_HANGING_SIGN, Models.GENERATED);

        itemModelGenerator.register(ModItems.CRIMSON_WISTERIA_FLOWER, Models.GENERATED);




    }
    private void registerSpear(ItemModelGenerator generator, Item spear) {
        // 1. Generates standard 2D inventory model: assets/crimson_moon/models/item/<name>.json
        generator.register(spear, Models.GENERATED);

        // 2. Generates handheld model: assets/crimson_moon/models/item/<name>_in_hand.json
        Identifier itemId = Registries.ITEM.getId(spear);
        Identifier inHandModelId = Identifier.of(itemId.getNamespace(), "item/" + itemId.getPath() + "_in_hand");

        SPEAR_IN_HAND.upload(
                inHandModelId,
                TextureMap.layer0(inHandModelId),
                generator.writer
        );
    }
    private void registerCaveVines(BlockStateModelGenerator generator, Block tipBlock, Block plantBlock) {
        Identifier tipNormal = Models.CROSS.upload(
                tipBlock,
                TextureMap.cross(tipBlock),
                generator.modelCollector
        );
        Identifier tipLit = Models.CROSS.upload(
                tipBlock,
                "_lit",
                TextureMap.cross(TextureMap.getSubId(tipBlock, "_lit")),
                generator.modelCollector
        );

        generator.blockStateCollector.accept(
                VariantsBlockStateSupplier.create(tipBlock)
                        .coordinate(BlockStateVariantMap.create(Properties.BERRIES)
                                .register(false, BlockStateVariant.create().put(VariantSettings.MODEL, tipNormal))
                                .register(true, BlockStateVariant.create().put(VariantSettings.MODEL, tipLit)))
        );

        Identifier plantNormal = Models.CROSS.upload(
                plantBlock,
                TextureMap.cross(plantBlock),
                generator.modelCollector
        );
        Identifier plantLit = Models.CROSS.upload(
                plantBlock,
                "_lit",
                TextureMap.cross(TextureMap.getSubId(plantBlock, "_lit")),
                generator.modelCollector
        );

        generator.blockStateCollector.accept(
                VariantsBlockStateSupplier.create(plantBlock)
                        .coordinate(BlockStateVariantMap.create(Properties.BERRIES)
                                .register(false, BlockStateVariant.create().put(VariantSettings.MODEL, plantNormal))
                                .register(true, BlockStateVariant.create().put(VariantSettings.MODEL, plantLit)))
        );
    }
}