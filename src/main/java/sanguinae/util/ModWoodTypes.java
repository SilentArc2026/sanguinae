package sanguinae.util;

import sanguinae.Sanguinae;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.minecraft.block.BlockSetType;
import net.minecraft.block.WoodType;
import net.minecraft.util.Identifier;

public class ModWoodTypes {
    public static final WoodType CHARRED = new WoodTypeBuilder().register(Identifier.of(Sanguinae.MOD_ID, "charred"), BlockSetType.OAK);
    public static final WoodType CRIMSON_WISTERIA = new WoodTypeBuilder().register(Identifier.of(Sanguinae.MOD_ID, "crimson_wisteria"), BlockSetType.OAK);
}