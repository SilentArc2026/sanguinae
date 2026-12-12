package sanguinae.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricTagProvider;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.BlockTags;
import sanguinae.block.ModBlocks;
import sanguinae.util.ModTags;

import java.util.concurrent.CompletableFuture;

public class ModBlockTagProvider extends FabricTagProvider.BlockTagProvider {
    public ModBlockTagProvider(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected void configure(RegistryWrapper.WrapperLookup lookup) {
        getOrCreateTagBuilder(BlockTags.NEEDS_IRON_TOOL)
                .add(ModBlocks.Vampyrite_Ore, ModBlocks.Vampyrite_Block, ModBlocks.Raw_Vampyrite_Block, ModBlocks.Deepslate_Vampyrite_Ore);
        getOrCreateTagBuilder(BlockTags.NEEDS_DIAMOND_TOOL)
                .add(ModBlocks.DARKSTEEL_ORE, ModBlocks.DEEPSLATE_DARKSTEEL_ORE, ModBlocks.DARKSTEEL_BLOCK, ModBlocks.DARKSTEEL_DOOR, ModBlocks.DARKSTEEL_TRAPDOOR);
        getOrCreateTagBuilder(BlockTags.CLIMBABLE)
                .add(ModBlocks.CHARRED_VINES, ModBlocks.CHARRED_VINES_PLANT, ModBlocks.CRIMSON_WISTERIA_VINE_BODY, ModBlocks.CRIMSON_WISTERIA_VINE_HEAD);
        getOrCreateTagBuilder(ModTags.Blocks.CHARRED_LOGS)
                .add(ModBlocks.CHARRED_LOG, ModBlocks.CHARRED_WOOD, ModBlocks.STRIPPED_CHARRED_LOG, ModBlocks.STRIPPED_CHARRED_WOOD);
        getOrCreateTagBuilder(ModTags.Blocks.CRIMSON_WISTERIA_LOGS)
                .add(ModBlocks.CRIMSON_WISTERIA_LOG, ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG, ModBlocks.CRIMSON_WISTERIA_WOOD, ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD);
        getOrCreateTagBuilder(BlockTags.LOGS_THAT_BURN)
                .add(ModBlocks.CHARRED_WOOD, ModBlocks.STRIPPED_CHARRED_LOG, ModBlocks.STRIPPED_CHARRED_WOOD, ModBlocks.CHARRED_LOG, ModBlocks.CRIMSON_WISTERIA_LOG, ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG, ModBlocks.CRIMSON_WISTERIA_WOOD, ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD);
    }
}
