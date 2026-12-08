package sanguinae.world;

import sanguinae.Sanguinae;
import net.minecraft.block.Blocks;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.structure.rule.RuleTest;
import net.minecraft.structure.rule.TagMatchRuleTest;
import net.minecraft.world.gen.blockpredicate.BlockPredicate;
import net.minecraft.world.gen.feature.*;
import net.minecraft.registry.Registerable;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;
import sanguinae.block.ModBlocks;
import sanguinae.world.feature.ModFeatures;

import java.util.List;

public class ModConfiguredFeatures {

    public static final RegistryKey<ConfiguredFeature<?, ?>> CHARRED_KEY = registerKey("charred");

    public static final RegistryKey<ConfiguredFeature<?, ?>> VAMPYRITE_ORE_KEY = registerKey("vampyrite_ore");
    public static final RegistryKey<ConfiguredFeature<?, ?>> DARKSTEEL_ORE_KEY = registerKey("darksteel_ore");


    public static void bootstrap(Registerable<ConfiguredFeature<?, ?>> context) {

        RuleTest stoneReplaceable = new TagMatchRuleTest(BlockTags.STONE_ORE_REPLACEABLES);
        RuleTest deepslateReplaceable = new TagMatchRuleTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);

        List<OreFeatureConfig.Target> overworldVampyriteOres =
                List.of(OreFeatureConfig.createTarget(stoneReplaceable, ModBlocks.Vampyrite_Ore.getDefaultState()),
                        OreFeatureConfig.createTarget(deepslateReplaceable, ModBlocks.Deepslate_Vampyrite_Ore.getDefaultState()));
        List<OreFeatureConfig.Target> overworldDarksteelOres =
                List.of(OreFeatureConfig.createTarget(stoneReplaceable, ModBlocks.DARKSTEEL_ORE.getDefaultState()),
                        OreFeatureConfig.createTarget(deepslateReplaceable, ModBlocks.DEEPSLATE_DARKSTEEL_ORE.getDefaultState()));

        register(context, CHARRED_KEY, ModFeatures.CHARRED_HUGE_FUNGUS, new HugeFungusFeatureConfig(
                Blocks.GRASS_BLOCK.getDefaultState(),
                ModBlocks.CHARRED_LOG.getDefaultState(),
                ModBlocks.CHARRED_WART_BLOCK.getDefaultState(),
                ModBlocks.GLOOMLIGHT.getDefaultState(),
                BlockPredicate.matchingBlockTag(BlockTags.REPLACEABLE_BY_TREES), false));

        register(context, VAMPYRITE_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldVampyriteOres, 12));
        register(context, DARKSTEEL_ORE_KEY, Feature.ORE, new OreFeatureConfig(overworldDarksteelOres, 12));
    }


    public static RegistryKey<ConfiguredFeature<?, ?>> registerKey(String name) {
        return RegistryKey.of(RegistryKeys.CONFIGURED_FEATURE, Identifier.of(Sanguinae.MOD_ID, name));
    }

    private static <FC extends FeatureConfig, F extends Feature<FC>> void register(Registerable<ConfiguredFeature<?, ?>> context,
                                                                                   RegistryKey<ConfiguredFeature<?, ?>> key, F feature, FC configuration) {
        context.register(key, new ConfiguredFeature<>(feature, configuration));
    }
}