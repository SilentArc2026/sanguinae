package sanguinae.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.block.Block;
import net.minecraft.data.family.BlockFamily;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.data.server.recipe.ShapedRecipeJsonBuilder;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.resource.featuretoggle.FeatureFlags;
import net.minecraft.util.Identifier;
import sanguinae.block.ModBlocks;
import sanguinae.item.ModItems;
import sanguinae.util.ModTags;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;

public class ModRecipeGenerator extends FabricRecipeProvider {
    public ModRecipeGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> registriesFuture) {
        super(output, registriesFuture);
    }
    private void offerSpearRecipe(RecipeExporter exporter, Item output, Item material) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, output)
                .pattern("  M")
                .pattern(" S ")
                .pattern("S  ")
                .input('M', material)
                .input('S', Items.STICK)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo(exporter);
    }
    private void offerBracerCraftingRecipe(RecipeExporter exporter, Item result, Item material) {
        ShapedRecipeJsonBuilder.create(RecipeCategory.COMBAT, result)
                .pattern("M M")
                .pattern("M M")
                .input('M', material)
                .criterion(hasItem(material), conditionsFromItem(material))
                .offerTo((RecipeExporter) exporter);
    }
    private void generateWoodSetRecipes(
            RecipeExporter exporter,
            TagKey<Item> logItemTag,
            Block log, Block strippedLog, Block wood, Block strippedWood,
            Block planks, Block stairs, Block slab, Block fence, Block fenceGate,
            Block door, Block trapdoor, Block pressurePlate, Block button,
            Block standingSign, Block wallSign, ItemConvertible hangingSignItem,
            ItemConvertible boatItem, ItemConvertible chestBoatItem
    ) {
        offerPlanksRecipe((RecipeExporter) exporter, planks, logItemTag, 4);
        offerBarkBlockRecipe((RecipeExporter) exporter, wood, log);
        offerBarkBlockRecipe((RecipeExporter) exporter, strippedWood, strippedLog);
        offerHangingSignRecipe((RecipeExporter) exporter, hangingSignItem, strippedLog);

        offerBoatRecipe((RecipeExporter) exporter, boatItem, planks);
        offerChestBoatRecipe((RecipeExporter) exporter, chestBoatItem, boatItem);

        BlockFamily family = new BlockFamily.Builder(planks)
                .stairs(stairs)
                .slab(slab)
                .fence(fence)
                .fenceGate(fenceGate)
                .door(door)
                .trapdoor(trapdoor)
                .pressurePlate(pressurePlate)
                .button(button)
                .sign(standingSign, wallSign)
                .group("wooden")
                .unlockCriterionName("has_planks")
                .build();

        generateFamily(exporter, family, FeatureFlags.VANILLA_FEATURES);
    }
    private <RecipeJsonProvider> void generateFamily(Consumer<RecipeJsonProvider> exporter, BlockFamily family) {

    }

    @Override
    public void generate(RecipeExporter exporter) {

        generateWoodSetRecipes(
                exporter,
                ModTags.Items.CHARRED_LOGS,
                ModBlocks.CHARRED_LOG,
                ModBlocks.STRIPPED_CHARRED_LOG,
                ModBlocks.CHARRED_WOOD,
                ModBlocks.STRIPPED_CHARRED_WOOD,
                ModBlocks.CHARRED_PLANKS,
                ModBlocks.CHARRED_STAIRS,
                ModBlocks.CHARRED_SLAB,
                ModBlocks.CHARRED_FENCE,
                ModBlocks.CHARRED_FENCE_GATE,
                ModBlocks.CHARRED_DOOR,
                ModBlocks.CHARRED_TRAPDOOR,
                ModBlocks.CHARRED_PRESSURE_PLATE,
                ModBlocks.CHARRED_BUTTON,
                ModBlocks.CHARRED_SIGN,
                ModBlocks.CHARRED_WALL_SIGN,
                ModItems.CHARRED_HANGING_SIGN,
                ModItems.CHARRED_BOAT,
                ModItems.CHARRED_CHEST_BOAT
        );
        generateWoodSetRecipes(
                exporter,
                ModTags.Items.CRIMSON_WISTERIA_LOGS,
                ModBlocks.CRIMSON_WISTERIA_LOG,
                ModBlocks.STRIPPED_CRIMSON_WISTERIA_LOG,
                ModBlocks.CRIMSON_WISTERIA_WOOD,
                ModBlocks.STRIPPED_CRIMSON_WISTERIA_WOOD,
                ModBlocks.CRIMSON_WISTERIA_PLANKS,
                ModBlocks.CRIMSON_WISTERIA_STAIRS,
                ModBlocks.CRIMSON_WISTERIA_SLAB,
                ModBlocks.CRIMSON_WISTERIA_FENCE,
                ModBlocks.CRIMSON_WISTERIA_FENCE_GATE,
                ModBlocks.CRIMSON_WISTERIA_DOOR,
                ModBlocks.CRIMSON_WISTERIA_TRAPDOOR,
                ModBlocks.CRIMSON_WISTERIA_PRESSURE_PLATE,
                ModBlocks.CRIMSON_WISTERIA_BUTTON,
                ModBlocks.CRIMSON_WISTERIA_SIGN,
                ModBlocks.CRIMSON_WISTERIA_WALL_SIGN,
                ModItems.CRIMSON_WISTERIA_HANGING_SIGN,
                ModItems.CRIMSON_WISTERIA_BOAT,
                ModItems.CRIMSON_WISTERIA_CHEST_BOAT
        );
        offerSpearRecipe(exporter, ModItems.VAMPYRITE_SPEAR, ModItems.VAMPYRITE_INGOT);
        offerSpearRecipe(exporter, ModItems.DARKSTEEL_PIKE, ModItems.DARKSTEEL_INGOT);

        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.Vampyrite_Block)
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .input('C', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(ModItems.VAMPYRITE_INGOT), conditionsFromItem(ModItems.VAMPYRITE_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.Vampyrite_Block) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.Raw_Vampyrite_Block)
                .pattern("CCC")
                .pattern("CCC")
                .pattern("CCC")
                .input('C', ModItems.RAW_VAMPYRITE)
                .criterion(hasItem(ModItems.RAW_VAMPYRITE), conditionsFromItem(ModItems.RAW_VAMPYRITE))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.Raw_Vampyrite_Block) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_HELMET)
                .pattern("VVV")
                .pattern("V V")
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(ModItems.VAMPYRITE_INGOT), conditionsFromItem(ModItems.VAMPYRITE_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_HELMET) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_CHESTPLATE)
                .pattern("V V")
                .pattern("VVV")
                .pattern("VVV")
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(ModItems.VAMPYRITE_INGOT), conditionsFromItem(ModItems.VAMPYRITE_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_CHESTPLATE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_LEGGINGS)
                .pattern("VVV")
                .pattern("V V")
                .pattern("V V")
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(ModItems.VAMPYRITE_INGOT), conditionsFromItem(ModItems.VAMPYRITE_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_LEGGINGS) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_BOOTS)
                .pattern("V V")
                .pattern("V V")
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(ModItems.VAMPYRITE_INGOT), conditionsFromItem(ModItems.VAMPYRITE_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_BOOTS) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_SWORD)
                .pattern("V")
                .pattern("V")
                .pattern("D")
                .input('D', Items.STICK)
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(Items.STICK), conditionsFromItem(Items.STICK))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_SWORD) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_SHOVEL)
                .pattern("V")
                .pattern("D")
                .pattern("D")
                .input('D', Items.STICK)
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(Items.STICK), conditionsFromItem(Items.STICK))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_SHOVEL) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_PICKAXE)
                .pattern("VVV")
                .pattern(" D ")
                .pattern(" D ")
                .input('D', Items.STICK)
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(Items.STICK), conditionsFromItem(Items.STICK))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_PICKAXE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_AXE)
                .pattern("VV")
                .pattern("VD")
                .pattern(" D")
                .input('D', Items.STICK)
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(Items.STICK), conditionsFromItem(Items.STICK))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_AXE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.VAMPYRITE_HOE)
                .pattern("VV")
                .pattern(" D")
                .pattern(" D")
                .input('D', Items.STICK)
                .input('V', ModItems.VAMPYRITE_INGOT)
                .criterion(hasItem(Items.STICK), conditionsFromItem(Items.STICK))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.VAMPYRITE_HOE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_PICKAXE)
                .pattern("DDD")
                .pattern(" S ")
                .pattern(" S ")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_PICKAXE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_HATCHET)
                .pattern("DD")
                .pattern("DS")
                .pattern(" S")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_HATCHET) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_DAGGER)
                .pattern("D")
                .pattern("D")
                .pattern("S")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_DAGGER) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_SPADE)
                .pattern("D")
                .pattern("S")
                .pattern("S")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_SPADE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_TROWEL)
                .pattern("DD")
                .pattern(" S")
                .pattern(" S")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .input('S', Items.STICK)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_TROWEL) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DARKSTEEL_DOOR, 3)
                .pattern("DD")
                .pattern("DD")
                .pattern("DD")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.DARKSTEEL_DOOR) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_HELMET)
                .pattern("DDD")
                .pattern("D D")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_HELMET) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_CHESTPLATE)
                .pattern("D D")
                .pattern("DDD")
                .pattern("DDD")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_CHESTPLATE) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_LEGGINGS)
                .pattern("DDD")
                .pattern("D D")
                .pattern("D D")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_LEGGINGS) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_BOOTS)
                .pattern("D D")
                .pattern("D D")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_BOOTS) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DARKSTEEL_TRAPDOOR)
                .pattern("DD")
                .pattern("DD")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.DARKSTEEL_TRAPDOOR) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_HORSE_ARMOR)
                .pattern("D D")
                .pattern("DDD")
                .pattern("D D")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_HORSE_ARMOR) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DARKSTEEL_BARS, 16)
                .pattern("DDD")
                .pattern("DDD")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.DARKSTEEL_BARS) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DARKSTEEL_LANTERN)
                .pattern("DDD")
                .pattern("DTD")
                .pattern("DDD")
                .input('D', ModItems.DARKSTEEL_NUGGET)
                .input('T', Items.TORCH)
                .criterion(hasItem(ModItems.DARKSTEEL_NUGGET), conditionsFromItem(ModItems.DARKSTEEL_NUGGET))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.DARKSTEEL_LANTERN) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DARKSTEEL_SOUL_LANTERN)
                .pattern("DDD")
                .pattern("DTD")
                .pattern("DDD")
                .input('D', ModItems.DARKSTEEL_NUGGET)
                .input('T', Items.SOUL_TORCH)
                .criterion(hasItem(ModItems.DARKSTEEL_NUGGET), conditionsFromItem(ModItems.DARKSTEEL_NUGGET))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.DARKSTEEL_SOUL_LANTERN) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_NUGGET)
                .pattern("D")
                .input('D', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_NUGGET) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModItems.DARKSTEEL_INGOT)
                .pattern("DDD")
                .pattern("DDD")
                .pattern("DDD")
                .input('D', ModItems.DARKSTEEL_NUGGET)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModItems.DARKSTEEL_INGOT) + "_"));
        ShapedRecipeJsonBuilder.create(RecipeCategory.MISC, ModBlocks.DARKSTEEL_CHAIN)
                .pattern("N")
                .pattern("I")
                .pattern("N")
                .input('N', ModItems.DARKSTEEL_NUGGET)
                .input('I', ModItems.DARKSTEEL_INGOT)
                .criterion(hasItem(ModItems.DARKSTEEL_INGOT), conditionsFromItem(ModItems.DARKSTEEL_INGOT))
                .offerTo((RecipeExporter) exporter, Identifier.of(getRecipeName(ModBlocks.DARKSTEEL_CHAIN) + "_"));

        offerReversibleCompactingRecipes((RecipeExporter) exporter, RecipeCategory.MISC, ModItems.VAMPYRITE_INGOT, RecipeCategory.MISC, ModBlocks.Vampyrite_Block);
        offerReversibleCompactingRecipes((RecipeExporter) exporter, RecipeCategory.MISC, ModItems.DARKSTEEL_INGOT, RecipeCategory.MISC, ModBlocks.DARKSTEEL_BLOCK);

        offerBracerCraftingRecipe(exporter, ModItems.LEATHER_BRACERS, Items.LEATHER);
        offerBracerCraftingRecipe(exporter, ModItems.CHAIN_FISHNETS, Items.CHAIN);
        offerBracerCraftingRecipe(exporter, ModItems.IRON_BRACERS, Items.IRON_INGOT);
        offerBracerCraftingRecipe(exporter, ModItems.GOLD_BRACERS, Items.GOLD_INGOT);
        offerBracerCraftingRecipe(exporter, ModItems.DIAMOND_BRACERS, Items.DIAMOND);
        offerBracerCraftingRecipe(exporter, ModItems.DARKSTEEL_BRACERS, ModItems.DARKSTEEL_INGOT);
        offerBracerCraftingRecipe(exporter, ModItems.VAMPYRITE_BRACERS, ModItems.VAMPYRITE_INGOT);
        offerBracerCraftingRecipe(exporter, ModItems.COPPER_BRACERS, Items.COPPER_INGOT);

        offerSmelting((RecipeExporter) exporter, List.of(ModItems.RAW_VAMPYRITE, ModBlocks.Vampyrite_Ore, ModBlocks.Deepslate_Vampyrite_Ore),
                RecipeCategory.MISC, ModItems.VAMPYRITE_INGOT, .25f, 200, "vampyrite_ingot");
        offerBlasting((RecipeExporter) exporter, List.of(ModItems.RAW_VAMPYRITE, ModBlocks.Vampyrite_Ore, ModBlocks.Deepslate_Vampyrite_Ore),
                RecipeCategory.MISC, ModItems.VAMPYRITE_INGOT, .25f, 200, "vampyrite_ingot");


    }
}
