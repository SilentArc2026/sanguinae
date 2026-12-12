package sanguinae.world.gen;

import sanguinae.world.tree.ModTreeDecorators;

public class ModWorldGeneration {
    public static void generateModWorldGeneration() {
        ModOreGeneration.generateOres();

        ModTreeGeneration.generateTrees();

        ModTreeDecorators.registerTreeDecorators();

    }
}
