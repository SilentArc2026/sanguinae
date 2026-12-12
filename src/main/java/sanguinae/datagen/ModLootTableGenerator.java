package sanguinae.datagen;

import net.minecraft.item.ItemConvertible;
import net.minecraft.loot.condition.RandomChanceLootCondition;
import net.minecraft.loot.condition.SurvivesExplosionLootCondition;
import sanguinae.block.ModBlocks;
import sanguinae.item.ModItems;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricBlockLootTableProvider;
import net.minecraft.block.Block;
import net.minecraft.loot.LootPool;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.condition.BlockStatePropertyLootCondition;
import net.minecraft.loot.entry.ItemEntry;
import net.minecraft.loot.provider.number.ConstantLootNumberProvider;
import net.minecraft.predicate.StatePredicate;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.state.property.Properties;

import java.util.concurrent.CompletableFuture;

public class ModLootTableGenerator extends FabricBlockLootTableProvider {

    public ModLootTableGenerator(FabricDataOutput dataOutput, CompletableFuture<RegistryWrapper.WrapperLookup> registryLookup) {
        super(dataOutput, registryLookup);
    }

    @Override
    public void generate() {
        addDrop(ModBlocks.Vampyrite_Block);
        addDrop(ModBlocks.Raw_Vampyrite_Block);
        addDrop(ModBlocks.DARKSTEEL_TRAPDOOR);
        addDrop(ModBlocks.CHARRED_DOOR, doorDrops(ModBlocks.CHARRED_DOOR));
        addDrop(ModBlocks.CHARRED_SLAB, slabDrops(ModBlocks.CHARRED_SLAB));
        addDrop(ModBlocks.DARKSTEEL_DOOR, doorDrops(ModBlocks.DARKSTEEL_DOOR));
        addDrop(ModBlocks.CHARRED_PLANKS);
        addDrop(ModBlocks.CHARRED_LOG);
        addDrop(ModBlocks.CHARRED_WOOD);
        addDrop(ModBlocks.CHARRED_FENCE);
        addDrop(ModBlocks.CHARRED_FENCE_GATE);
        addDrop(ModBlocks.CHARRED_TRAPDOOR);
        addDrop(ModBlocks.CHARRED_STAIRS);
        addDrop(ModBlocks.CHARRED_BUTTON);
        addDrop(ModBlocks.CHARRED_FUNGUS);
        addDrop(ModBlocks.CHARRED_PRESSURE_PLATE);
        addDrop(ModBlocks.STRIPPED_CHARRED_LOG);
        addDrop(ModBlocks.STRIPPED_CHARRED_WOOD);
        addDrop(ModBlocks.CHARRED_SIGN);
        addDrop(ModBlocks.CHARRED_HANGING_SIGN);
        addDrop(ModBlocks.CRIMSON_WISTERIA_DOOR, doorDrops(ModBlocks.CRIMSON_WISTERIA_DOOR));
        addDrop(ModBlocks.CRIMSON_WISTERIA_SLAB, slabDrops(ModBlocks.CRIMSON_WISTERIA_SLAB));
        addDrop(ModBlocks.CRIMSON_WISTERIA_PLANKS);
        addDrop(ModBlocks.CRIMSON_WISTERIA_LOG);
        addDrop(ModBlocks.CRIMSON_WISTERIA_WOOD);
        addDrop(ModBlocks.CRIMSON_WISTERIA_FENCE);
        addDrop(ModBlocks.CRIMSON_WISTERIA_FENCE_GATE);
        addDrop(ModBlocks.CRIMSON_WISTERIA_TRAPDOOR);
        addDrop(ModBlocks.CRIMSON_WISTERIA_STAIRS);
        addDrop(ModBlocks.CRIMSON_WISTERIA_BUTTON);
        addDrop(ModBlocks.CRIMSON_WISTERIA_SAPLING);
        addDrop(ModBlocks.CRIMSON_WISTERIA_PRESSURE_PLATE);
        addDrop(ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG);
        addDrop(ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD);
        addDrop(ModBlocks.CRIMSON_WISTERIA_SIGN);
        addDrop(ModBlocks.CRIMSON_WISTERIA_HANGING_SIGN);
        addDrop(ModBlocks.GLOOMLIGHT);
        addDrop(ModBlocks.DARKSTEEL_BARS);
        addDrop(ModBlocks.DARKSTEEL_LANTERN);
        addDrop(ModBlocks.DARKSTEEL_SOUL_LANTERN);
        addDrop(ModBlocks.DARKSTEEL_CHAIN);
        addDrop(ModBlocks.DARKSTEEL_BLOCK);
        addDrop(ModBlocks.CHARRED_LILY_PAD);
        addPottedPlantDrops(ModBlocks.POTTED_CHARRED_FUNGUS);
        addDrop(ModBlocks.Vampyrite_Ore, oreDrops(ModBlocks.Vampyrite_Ore, ModItems.RAW_VAMPYRITE));
        addDrop(ModBlocks.Deepslate_Vampyrite_Ore, oreDrops(ModBlocks.Deepslate_Vampyrite_Ore, ModItems.RAW_VAMPYRITE));
        addDrop(ModBlocks.DEEPSLATE_DARKSTEEL_ORE, oreDrops(ModBlocks.DEEPSLATE_DARKSTEEL_ORE, ModItems.DARKSTEEL_INGOT));
        addDrop(ModBlocks.DARKSTEEL_ORE, oreDrops(ModBlocks.DARKSTEEL_ORE, ModItems.DARKSTEEL_INGOT));
        addDrop(ModBlocks.CRIMSON_WISTERIA_LEAVES, leavesDrops(ModBlocks.CRIMSON_WISTERIA_LEAVES, ModBlocks.CRIMSON_WISTERIA_SAPLING, 0.5f));
        addDrop(ModBlocks.CRIMSON_WISTERIA_VINE_HEAD, block -> dropsWithChance(ModItems.CRIMSON_WISTERIA_FLOWER, 0.1f));
        addDrop(ModBlocks.CRIMSON_WISTERIA_VINE_BODY, block -> dropsWithChance(ModItems.CRIMSON_WISTERIA_FLOWER, 0.1f));

        addDrop(ModBlocks.CHARRED_VINES, berryVineDrops(ModBlocks.CHARRED_VINES));
        addDrop(ModBlocks.CHARRED_VINES_PLANT, berryVineDrops(ModBlocks.CHARRED_VINES_PLANT));
        addDrop(ModBlocks.CHARRED_WART_BLOCK);


    }
    private LootTable.Builder berryVineDrops(Block vineBlock) {
        return LootTable.builder().pool(
                LootPool.builder()
                        .with(ItemEntry.builder(ModItems.GLOOM_BERRIES))
                        .conditionally(
                                BlockStatePropertyLootCondition.builder(vineBlock)
                                        .properties(StatePredicate.Builder.create().exactMatch(Properties.BERRIES, true))
                        )
        );
    }

    private LootTable.Builder silkTouchOrShearsDrop(Block block) {
        return LootTable.builder()
                .pool(LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0f))
                        .conditionally(this.createWithShearsOrSilkTouchCondition())
                        .with(ItemEntry.builder(block))
                );
    }

    private LootTable.Builder dropsWithChance(ItemConvertible drop, float chance) {
        return LootTable.builder().pool(
                LootPool.builder()
                        .rolls(ConstantLootNumberProvider.create(1.0F))
                        .with(ItemEntry.builder(drop))
                        .conditionally(SurvivesExplosionLootCondition.builder())
                        .conditionally(RandomChanceLootCondition.builder(chance))
        );
    }
}
