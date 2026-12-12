package sanguinae.world.tree;

import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.minecraft.world.gen.treedecorator.TreeDecoratorType;
import sanguinae.Sanguinae;


public class ModTreeDecorators {

    public static final TreeDecoratorType<CrimsonWisteriaTreeDecorator> WISTERIA_VINES =
            Registry.register(
                    Registries.TREE_DECORATOR_TYPE,
                    Identifier.of(Sanguinae.MOD_ID, "wisteria_vines"),
                    new TreeDecoratorType<>(CrimsonWisteriaTreeDecorator.CODEC)
            );

    public static void registerTreeDecorators() {
        Sanguinae.LOGGER.info("Registering Tree Decorators for " + Sanguinae.MOD_ID);
    }
}

