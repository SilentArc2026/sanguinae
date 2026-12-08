package sanguinae.world.feature;


import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.feature.Feature;
import net.minecraft.world.gen.feature.HugeFungusFeatureConfig;
import sanguinae.Sanguinae;

public class ModFeatures {
    public static final Feature<HugeFungusFeatureConfig> CHARRED_HUGE_FUNGUS = Registry.register(
            Registries.FEATURE,
            Identifier.of(Sanguinae.MOD_ID, "charred_huge_fungus"),
            new CharredHugeFungusFeature(HugeFungusFeatureConfig.CODEC)
    );

    public static void registerModFeatures() {
    }
}
