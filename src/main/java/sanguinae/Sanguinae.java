package sanguinae;

import net.fabricmc.api.ModInitializer;

import net.minecraft.util.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import sanguinae.block.ModBlocks;
import sanguinae.entity.ModBoats;
import sanguinae.item.ModItemGroup;
import sanguinae.item.ModItems;
import sanguinae.world.gen.ModWorldGeneration;
import sanguinae.world.feature.ModFeatures;

public class Sanguinae implements ModInitializer {
	public static final String MOD_ID = "sanguinae";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroup.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModWorldGeneration.generateModWorldGeneration();
		ModBoats.registerBoats();
		ModFeatures.registerModFeatures();

	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}
