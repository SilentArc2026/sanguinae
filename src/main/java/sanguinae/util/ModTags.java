package sanguinae.util;

import sanguinae.Sanguinae;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;

public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> CHARRED_LOGS =
                createBlockTag("charred_logs");
        public static final TagKey<Block> CRIMSON_WISTERIA_LOGS =
                createBlockTag("crimson_wisteria_logs");

        private static TagKey<Block> createBlockTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of(Sanguinae.MOD_ID, name));
        }
        private static TagKey<Block> createCommonBlockTag(String name) {
            return TagKey.of(RegistryKeys.BLOCK, Identifier.of("c", name));
        }
    }

    public static class Items {
        public static final TagKey<Item> CHARRED_LOGS = createItemTag("charred_logs");
        public static final TagKey<Item> CRIMSON_WISTERIA_LOGS = createItemTag("crimson_wisteria_logs");

        public static TagKey<Item> createItemTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of(Sanguinae.MOD_ID, name));
        }
        private static TagKey<Item> createCommonItemTag(String name) {
            return TagKey.of(RegistryKeys.ITEM, Identifier.of("c", name));
        }
    }
}