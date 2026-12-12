package sanguinae.world.tree;

import net.minecraft.block.SaplingGenerator;
import net.minecraft.util.Identifier;
import sanguinae.Sanguinae;
import sanguinae.world.ModConfiguredFeatures;

import java.util.Optional;

public class ModSaplingGenerator {
    public static final SaplingGenerator CHARRED = new SaplingGenerator(
            Identifier.of(Sanguinae.MOD_ID, "charred").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.CHARRED_KEY),
            Optional.empty()
    );
    public static final SaplingGenerator CRIMSON_WISTERIA = new SaplingGenerator(
            Identifier.of(Sanguinae.MOD_ID, "charred").toString(),
            Optional.empty(),
            Optional.of(ModConfiguredFeatures.CRIMSON_WISTERIA_KEY),
            Optional.empty()
    );
}