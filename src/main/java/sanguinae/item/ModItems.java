package sanguinae.item;

import com.blackgear.vanillabackport.common.level.items.spear.SpearItem;
import com.terraformersmc.terraform.boat.api.item.TerraformBoatItemHelper;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroupEntries;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import sanguinae.Sanguinae;
import sanguinae.block.ModBlocks;
import sanguinae.entity.ModBoats;
import sanguinae.item.custom.BracerItem;

public class ModItems {

    public static final Item VAMPYRITE_INGOT = registerItem("vampyrite_ingot",
            new Item(new Item.Settings()));
    public static final Item RAW_VAMPYRITE = registerItem("raw_vampyrite",
            new Item(new Item.Settings()));
    public static final Item GLOOM_BERRIES = registerItem("gloom_berries",
            new AliasedBlockItem(ModBlocks.CHARRED_VINES, new Item.Settings().food(ModFoodComponents.GLOOM_BERRIES)));
    public static final Item DARKSTEEL_INGOT = registerItem("darksteel_ingot",
            new Item(new Item.Settings().fireproof()));
    public static final Item DARKSTEEL_NUGGET = registerItem("darksteel_nugget",
            new Item(new Item.Settings().fireproof()));

    public static final Item VAMPYRITE_BRACERS = registerItem("vampyrite_bracers",
            new BracerItem(ModArmorMaterials.VAMPYRITE, 2, 2, new Item.Settings(), 35));
    public static final Item COPPER_BRACERS = registerItem("copper_bracers",
            new BracerItem(ModArmorMaterials.COPPER, 2, 1, new Item.Settings(), 11));
    public static final Item DARKSTEEL_BRACERS = registerItem("darksteel_bracers",
            new BracerItem(ModArmorMaterials.DARKSTEEL, 4, 5, new Item.Settings().fireproof(), 50));
    public static final Item DIAMOND_BRACERS = registerItem("diamond_bracers",
            new BracerItem(ArmorMaterials.DIAMOND, 3, 3, new Item.Settings(), 33));
    public static final Item GOLD_BRACERS = registerItem("gold_bracers",
            new BracerItem(ArmorMaterials.GOLD, 2, 1, new Item.Settings(), 7));
    public static final Item IRON_BRACERS = registerItem("iron_bracers",
            new BracerItem(ArmorMaterials.IRON, 2, 2, new Item.Settings(), 15));
    public static final Item LEATHER_BRACERS = registerItem("leather_bracers",
            new BracerItem(ArmorMaterials.LEATHER, 1, 1, new Item.Settings(), 5));
    public static final Item NETHERITE_BRACERS = registerItem("netherite_bracers",
            new BracerItem(ArmorMaterials.NETHERITE, 4, 4, new Item.Settings().fireproof(), 37));
    public static final Item CHAIN_FISHNETS = registerItem("chain_fishnets",
            new BracerItem(ArmorMaterials.CHAIN, 1, 2, new Item.Settings(), 15));

    public static final Item DARKSTEEL_HELMET = registerItem("darksteel_helmet",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.HELMET,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(50))));
    public static final Item DARKSTEEL_CHESTPLATE = registerItem("darksteel_chestplate",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(50))));
    public static final Item DARKSTEEL_LEGGINGS = registerItem("darksteel_leggings",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(50))));
    public static final Item DARKSTEEL_BOOTS = registerItem("darksteel_boots",
            new ArmorItem(ModArmorMaterials.DARKSTEEL, ArmorItem.Type.BOOTS,
                    new Item.Settings().fireproof().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(50))));

    public static final Item VAMPYRITE_HELMET = registerItem("vampyrite_helmet",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.HELMET,
                    new Item.Settings().maxDamage(ArmorItem.Type.HELMET.getMaxDamage(35))));
    public static final Item VAMPYRITE_CHESTPLATE = registerItem("vampyrite_chestplate",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.CHESTPLATE,
                    new Item.Settings().maxDamage(ArmorItem.Type.CHESTPLATE.getMaxDamage(35))));
    public static final Item VAMPYRITE_LEGGINGS = registerItem("vampyrite_leggings",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.LEGGINGS,
                    new Item.Settings().maxDamage(ArmorItem.Type.LEGGINGS.getMaxDamage(35))));
    public static final Item VAMPYRITE_BOOTS = registerItem("vampyrite_boots",
            new ArmorItem(ModArmorMaterials.VAMPYRITE, ArmorItem.Type.BOOTS,
                    new Item.Settings().maxDamage(ArmorItem.Type.BOOTS.getMaxDamage(35))));

    public static final Item CRIMSON_WISTERIA_FLOWER = registerItem("crimson_wisteria_flower",
            new AliasedBlockItem(ModBlocks.CRIMSON_WISTERIA_VINE_HEAD, new Item.Settings()));


    public static final Item CHARRED_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CHARRED_BOAT_ID, ModBoats.CHARRED_BOAT_KEY, false);
    public static final Item CHARRED_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CHARRED_CHEST_BOAT_ID, ModBoats.CHARRED_BOAT_KEY, true);

    public static final Item CHARRED_SIGN = registerItem("charred_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.CHARRED_SIGN, ModBlocks.CHARRED_WALL_SIGN));
    public static final Item CHARRED_HANGING_SIGN = registerItem("charred_hanging_sign",
            new HangingSignItem(ModBlocks.CHARRED_HANGING_SIGN, ModBlocks.CHARRED_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));

    public static final Item CRIMSON_WISTERIA_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CRIMSON_WISTERIA_BOAT_ID, ModBoats.CRIMSON_WISTERIA_BOAT_KEY, false);
    public static final Item CRIMSON_WISTERIA_CHEST_BOAT = TerraformBoatItemHelper.registerBoatItem(ModBoats.CRIMSON_WISTERIA_CHEST_BOAT_ID, ModBoats.CRIMSON_WISTERIA_BOAT_KEY, true);

    public static final Item CRIMSON_WISTERIA_SIGN = registerItem("crimson_wisteria_sign",
            new SignItem(new Item.Settings().maxCount(16), ModBlocks.CRIMSON_WISTERIA_SIGN, ModBlocks.CRIMSON_WISTERIA_WALL_SIGN));
    public static final Item CRIMSON_WISTERIA_HANGING_SIGN = registerItem("crimson_wisteria_hanging_sign",
            new HangingSignItem(ModBlocks.CRIMSON_WISTERIA_HANGING_SIGN, ModBlocks.CRIMSON_WISTERIA_HANGING_WALL_SIGN, new Item.Settings().maxCount(16)));

    public static final Item DARKSTEEL_HORSE_ARMOR = registerItem("darksteel_horse_armor",
            new AnimalArmorItem(ModArmorMaterials.DARKSTEEL, AnimalArmorItem.Type.EQUESTRIAN, false, new Item.Settings().maxCount(1)));

    public static final Item DARKSTEEL_PIKE = registerItem("darksteel_pike",
            new SpearItem(
                    ModToolMaterial.DARKSTEEL,
                    1.15F, 1.25F, 0.45F,
                    1.60F, 6.20F, 4.25F, 4.30F,
                    7.75F, 3.80F, new Item.Settings().fireproof()));

    public static final Item VAMPYRITE_SPEAR = registerItem("vampyrite_spear",
            new SpearItem(
                    ModToolMaterial.VAMPYRITE,
                    1.05F, 1.075F, 0.50F,
                    2.00F, 7.00F, 5.00F, 4.80F,
                    8.50F, 4.30F, new Item.Settings()));

    public static final Item DARKSTEEL_DAGGER = registerItem("darksteel_dagger",
            new SwordItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 2, -2.0F))));
    public static final Item DARKSTEEL_PICKAXE = registerItem("darksteel_pickaxe",
            new PickaxeItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 1.0F, -2.8F))));
    public static final Item DARKSTEEL_HATCHET = registerItem("darksteel_hatchet",
            new AxeItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 5.0F, -3.0F))));
    public static final Item DARKSTEEL_SPADE = registerItem("darksteel_spade",
            new ShovelItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, 1.5F, -3.0F))));
    public static final Item DARKSTEEL_TROWEL = registerItem("darksteel_trowel",
            new HoeItem(ModToolMaterial.DARKSTEEL, new Item.Settings().fireproof()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.DARKSTEEL, -ModToolMaterial.DARKSTEEL.getAttackDamage(), 0.0F))));

    public static final Item VAMPYRITE_SWORD = registerItem("vampyrite_sword",
            new SwordItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(SwordItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 3, -2.4F))));
    public static final Item VAMPYRITE_PICKAXE = registerItem("vampyrite_pickaxe",
            new PickaxeItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(PickaxeItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 1.0F, -2.8F))));
    public static final Item VAMPYRITE_AXE = registerItem("vampyrite_axe",
            new AxeItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(AxeItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 5.0F, -3.0F))));
    public static final Item VAMPYRITE_SHOVEL = registerItem("vampyrite_shovel",
            new ShovelItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(ShovelItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, 1.5F, -3.0F))));
    public static final Item VAMPYRITE_HOE = registerItem("vampyrite_hoe",
            new HoeItem(ModToolMaterial.VAMPYRITE, new Item.Settings()
                    .attributeModifiers(HoeItem.createAttributeModifiers(ModToolMaterial.VAMPYRITE, -ModToolMaterial.VAMPYRITE.getAttackDamage(), 0.0F))));

    public static void registerModItems() {
        Sanguinae.LOGGER.info("Registering Mod Items for " + Sanguinae.MOD_ID);

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(ModItems::itemGroupIngredients);
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(LEATHER_BRACERS);
            entries.add(CHAIN_FISHNETS);
            entries.add(COPPER_BRACERS);
            entries.add(IRON_BRACERS);
            entries.add(GOLD_BRACERS);
            entries.add(DIAMOND_BRACERS);
            entries.add(NETHERITE_BRACERS);
        });
    }

    
    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(Sanguinae.MOD_ID, name), item);
    }

    private static void itemGroupIngredients(FabricItemGroupEntries entries) {

    }
}
