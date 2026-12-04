package vectorwing.farmersdelight.data.recipe;

import net.fabricmc.fabric.api.recipe.v1.ingredient.DefaultCustomIngredients;
import net.fabricmc.fabric.api.tag.convention.v2.ConventionalItemTags;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.state.properties.WoodType;
import vectorwing.farmersdelight.FarmersDelight;
import vectorwing.farmersdelight.common.crafting.ingredient.ItemAbilityIngredient;
import vectorwing.farmersdelight.common.registry.ModItems;
import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;
import vectorwing.farmersdelight.refabricated.ItemAbility;

public class CuttingRecipes
{

    public static void register(HolderLookup.Provider provider, RecipeOutput output) {
		HolderGetter<Item> holderGetter = provider.lookupOrThrow(Registries.ITEM);
		// Knife
		cuttingAnimalItems(holderGetter, output);
		cuttingVegetables(holderGetter, output);
		cuttingFoods(holderGetter, output);
		cuttingFlowers(holderGetter, output);

		// Pickaxe
		salvagingMinerals(output);

		// Axe
		strippingWood(holderGetter, output);
		salvagingWoodenFurniture(holderGetter, output);

		// Shovel
		diggingSediments(holderGetter, output);

		// Shears
		salvagingUsingShears(holderGetter, output);

		// Hoe
		salvagingBlockFromVehicle(holderGetter, output);
	}

	private static void cuttingAnimalItems(HolderGetter<Item> holderGetter, RecipeOutput output) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.BEEF), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.MINCED_BEEF.get(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.PORKCHOP), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.BACON.get(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CHICKEN), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.CHICKEN_CUTS.get(), 2)
				.addResult(Items.BONE_MEAL)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.COOKED_CHICKEN), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.COOKED_CHICKEN_CUTS.get(), 2)
				.addResult(Items.BONE_MEAL)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.COD), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.COD_SLICE.get(), 2)
				.addResult(Items.BONE_MEAL)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.COOKED_COD), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.COOKED_COD_SLICE.get(), 2)
				.addResult(Items.BONE_MEAL)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.SALMON), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.SALMON_SLICE.get(), 2)
				.addResult(Items.BONE_MEAL)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.COOKED_SALMON), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.COOKED_SALMON_SLICE.get(), 2)
				.addResult(Items.BONE_MEAL)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.HAM.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.PORKCHOP, 2)
				.addResult(Items.BONE)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.SMOKED_HAM.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.COOKED_PORKCHOP, 2)
				.addResult(Items.BONE)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.MUTTON), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.MUTTON_CHOPS.get(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.COOKED_MUTTON), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.COOKED_MUTTON_CHOPS.get(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.INK_SAC), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.black(), 2)
				.saveToFD(output);
	}

	private static void cuttingVegetables(HolderGetter<Item> holderGetter, RecipeOutput output) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.CABBAGE.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.CABBAGE_LEAF.get(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.RICE_PANICLE.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.RICE.get(), 1)
				.addResult(ModItems.STRAW.get())
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.MELON), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.MELON_SLICE, 9)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.PUMPKIN), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.PUMPKIN_SLICE.get(), 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.BROWN_MUSHROOM_COLONY.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.BROWN_MUSHROOM, 5)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.RED_MUSHROOM_COLONY.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.RED_MUSHROOM, 5)
				.saveToFD(output);
	}

	private static void cuttingFoods(HolderGetter<Item> holderGetter, RecipeOutput output) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.FOODS_DOUGH)), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.RAW_PASTA.get(), 1)
				.save(output, Identifier.fromNamespaceAndPath(FarmersDelight.MODID, "tag_dough"));
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.KELP_ROLL.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.KELP_ROLL_SLICE.get(), 3)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CAKE), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.CAKE_SLICE.get(), 7)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.APPLE_PIE.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.APPLE_PIE_SLICE.get(), 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.SWEET_BERRY_CHEESECAKE.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.SWEET_BERRY_CHEESECAKE_SLICE.get(), 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.CHOCOLATE_PIE.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.CHOCOLATE_PIE_SLICE.get(), 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.PUMPKIN_PIE), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.PUMPKIN_PIE_SLICE.get(), 4)
			.saveToFD(output);
	}

	private static void cuttingFlowers(HolderGetter<Item> holderGetter, RecipeOutput output) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.WITHER_ROSE), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.black(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CORNFLOWER), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.blue(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.BLUE_ORCHID), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.lightBlue(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.AZURE_BLUET), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.lightGray(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.OXEYE_DAISY), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.lightGray(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.WHITE_TULIP), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.lightGray(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.ALLIUM), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.magenta(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.ORANGE_TULIP), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.orange(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.PINK_TULIP), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.pink(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.RED_TULIP), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.red(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.POPPY), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.red(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.LILY_OF_THE_VALLEY), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.white(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.DANDELION), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.yellow(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.TORCHFLOWER), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.orange(), 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CLOSED_EYEBLOSSOM), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.gray(), 2)
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.OPEN_EYEBLOSSOM), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.orange(), 2)
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CACTUS_FLOWER), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.pink(), 2)
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.GOLDEN_DANDELION), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.DYE.yellow(), 2)
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_BEETROOTS.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.BEETROOT_SEEDS, 1)
				.addResult(Items.DYE.red())
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_CABBAGES.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.CABBAGE_SEEDS.get(), 1)
				.addResultWithChance(Items.DYE.yellow(), 0.5F, 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_CARROTS.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.CARROT, 1)
				.addResultWithChance(Items.DYE.lightGray(), 0.5F, 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_ONIONS.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.ONION.get(), 1)
				.addResult(Items.DYE.magenta(), 2)
				.addResultWithChance(Items.DYE.lime(), 0.1F)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_POTATOES.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), Items.POTATO, 1)
				.addResultWithChance(Items.DYE.purple(), 0.5F, 2)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_RICE.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.RICE.get(), 1)
				.addResultWithChance(ModItems.STRAW.get(), 0.5F)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WILD_TOMATOES.get()), Ingredient.of(holderGetter.getOrThrow(CommonTags.Items.TOOLS_KNIFE)), ModItems.TOMATO_SEEDS.get(), 1)
				.addResultWithChance(ModItems.TOMATO.get(), 0.2F)
				.addResultWithChance(Items.DYE.green(), 0.1F)
				.saveToFD(output);
	}

	private static void salvagingMinerals(RecipeOutput output) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.BRICKS), new ItemAbilityIngredient(ItemAbility.PICKAXE_DIG).toVanilla(), Items.BRICK, 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.NETHER_BRICKS), new ItemAbilityIngredient(ItemAbility.PICKAXE_DIG).toVanilla(), Items.NETHER_BRICK, 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.STONE), new ItemAbilityIngredient(ItemAbility.PICKAXE_DIG).toVanilla(), Items.COBBLESTONE, 1)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.DEEPSLATE), new ItemAbilityIngredient(ItemAbility.PICKAXE_DIG).toVanilla(), Items.COBBLED_DEEPSLATE, 1)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.QUARTZ_BLOCK), new ItemAbilityIngredient(ItemAbility.PICKAXE_DIG).toVanilla(), Items.QUARTZ, 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.AMETHYST_BLOCK), new ItemAbilityIngredient(ItemAbility.PICKAXE_DIG).toVanilla(), Items.AMETHYST_SHARD, 4)
				.saveToFD(output);
	}

	private static void strippingWood(HolderGetter<Item> holderGetter, RecipeOutput output) {
		stripLogForBark(holderGetter, output, Items.OAK_LOG, Items.STRIPPED_OAK_LOG);
		stripLogForBark(holderGetter, output, Items.OAK_WOOD, Items.STRIPPED_OAK_WOOD);
		stripLogForBark(holderGetter, output, Items.SPRUCE_LOG, Items.STRIPPED_SPRUCE_LOG);
		stripLogForBark(holderGetter, output, Items.SPRUCE_WOOD, Items.STRIPPED_SPRUCE_WOOD);
		stripLogForBark(holderGetter, output, Items.BIRCH_LOG, Items.STRIPPED_BIRCH_LOG);
		stripLogForBark(holderGetter, output, Items.BIRCH_WOOD, Items.STRIPPED_BIRCH_WOOD);
		stripLogForBark(holderGetter, output, Items.JUNGLE_LOG, Items.STRIPPED_JUNGLE_LOG);
		stripLogForBark(holderGetter, output, Items.JUNGLE_WOOD, Items.STRIPPED_JUNGLE_WOOD);
		stripLogForBark(holderGetter, output, Items.ACACIA_LOG, Items.STRIPPED_ACACIA_LOG);
		stripLogForBark(holderGetter, output, Items.ACACIA_WOOD, Items.STRIPPED_ACACIA_WOOD);
		stripLogForBark(holderGetter, output, Items.DARK_OAK_LOG, Items.STRIPPED_DARK_OAK_LOG);
		stripLogForBark(holderGetter, output, Items.DARK_OAK_WOOD, Items.STRIPPED_DARK_OAK_WOOD);
		stripLogForBark(holderGetter, output, Items.MANGROVE_LOG, Items.STRIPPED_MANGROVE_LOG);
		stripLogForBark(holderGetter, output, Items.MANGROVE_WOOD, Items.STRIPPED_MANGROVE_WOOD);
		stripLogForBark(holderGetter, output, Items.CHERRY_LOG, Items.STRIPPED_CHERRY_LOG);
		stripLogForBark(holderGetter, output, Items.CHERRY_WOOD, Items.STRIPPED_CHERRY_WOOD);
		stripLogForBark(holderGetter, output, Items.PALE_OAK_LOG, Items.STRIPPED_PALE_OAK_LOG);
		stripLogForBark(holderGetter, output, Items.PALE_OAK_WOOD, Items.STRIPPED_PALE_OAK_WOOD);
		stripLogForBark(holderGetter, output, Items.POPLAR_LOG, Items.STRIPPED_POPLAR_LOG);
		stripLogForBark(holderGetter, output, Items.POPLAR_WOOD, Items.STRIPPED_POPLAR_WOOD);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.BAMBOO_BLOCK), new ItemAbilityIngredient(ItemAbility.AXE_STRIP).toVanilla(), Items.STRIPPED_BAMBOO_BLOCK)
				.addResult(ModItems.STRAW.get())
				.addSound(SoundEvents.AXE_STRIP).saveToFD(output);
		stripLogForBark(holderGetter, output, Items.CRIMSON_STEM, Items.STRIPPED_CRIMSON_STEM);
		stripLogForBark(holderGetter, output, Items.CRIMSON_HYPHAE, Items.STRIPPED_CRIMSON_HYPHAE);
		stripLogForBark(holderGetter, output, Items.WARPED_STEM, Items.STRIPPED_WARPED_STEM);
		stripLogForBark(holderGetter, output, Items.WARPED_HYPHAE, Items.STRIPPED_WARPED_HYPHAE);
	}

	private static void salvagingWoodenFurniture(HolderGetter<Item> holderGetter, RecipeOutput output) {
		Ingredient axes = matchesTool(holderGetter, ItemAbility.AXE_DIG, ItemTags.AXES);
		salvagePlankFromFurniture(holderGetter, output, WoodType.OAK,
                Items.OAK_PLANKS, Items.OAK_DOOR, Items.OAK_TRAPDOOR, Items.OAK_SIGN, Items.OAK_HANGING_SIGN, Items.OAK_FENCE, Items.OAK_FENCE_GATE,
                Items.OAK_PRESSURE_PLATE, Items.OAK_BUTTON, Items.OAK_BOAT, ModItems.OAK_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.SPRUCE,
                Items.SPRUCE_PLANKS, Items.SPRUCE_DOOR, Items.SPRUCE_TRAPDOOR, Items.SPRUCE_SIGN, Items.SPRUCE_HANGING_SIGN, Items.SPRUCE_FENCE, Items.SPRUCE_FENCE_GATE,
                Items.SPRUCE_PRESSURE_PLATE, Items.SPRUCE_BUTTON, Items.SPRUCE_BOAT, ModItems.SPRUCE_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.BIRCH,
                Items.BIRCH_PLANKS, Items.BIRCH_DOOR, Items.BIRCH_TRAPDOOR, Items.BIRCH_SIGN, Items.BIRCH_HANGING_SIGN, Items.BIRCH_FENCE, Items.BIRCH_FENCE_GATE,
                Items.BIRCH_PRESSURE_PLATE, Items.BIRCH_BUTTON, Items.BIRCH_BOAT, ModItems.BIRCH_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.JUNGLE,
                Items.JUNGLE_PLANKS, Items.JUNGLE_DOOR, Items.JUNGLE_TRAPDOOR, Items.JUNGLE_SIGN, Items.JUNGLE_HANGING_SIGN, Items.JUNGLE_FENCE, Items.JUNGLE_FENCE_GATE,
                Items.JUNGLE_PRESSURE_PLATE, Items.JUNGLE_BUTTON, Items.JUNGLE_BOAT, ModItems.JUNGLE_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.ACACIA,
                Items.ACACIA_PLANKS, Items.ACACIA_DOOR, Items.ACACIA_TRAPDOOR, Items.ACACIA_SIGN, Items.ACACIA_HANGING_SIGN, Items.ACACIA_FENCE, Items.ACACIA_FENCE_GATE,
                Items.ACACIA_PRESSURE_PLATE, Items.ACACIA_BUTTON, Items.ACACIA_BOAT, ModItems.ACACIA_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.DARK_OAK,
                Items.DARK_OAK_PLANKS, Items.DARK_OAK_DOOR, Items.DARK_OAK_TRAPDOOR, Items.DARK_OAK_SIGN, Items.DARK_OAK_HANGING_SIGN, Items.DARK_OAK_FENCE, Items.DARK_OAK_FENCE_GATE,
                Items.DARK_OAK_PRESSURE_PLATE, Items.DARK_OAK_BUTTON, Items.DARK_OAK_BOAT, ModItems.DARK_OAK_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.MANGROVE,
                Items.MANGROVE_PLANKS, Items.MANGROVE_DOOR, Items.MANGROVE_TRAPDOOR, Items.MANGROVE_SIGN, Items.MANGROVE_HANGING_SIGN, Items.MANGROVE_FENCE, Items.MANGROVE_FENCE_GATE,
                Items.MANGROVE_PRESSURE_PLATE, Items.MANGROVE_BUTTON, Items.MANGROVE_BOAT, ModItems.MANGROVE_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.CHERRY,
                Items.CHERRY_PLANKS, Items.CHERRY_DOOR, Items.CHERRY_TRAPDOOR, Items.CHERRY_SIGN, Items.CHERRY_HANGING_SIGN, Items.CHERRY_FENCE, Items.CHERRY_FENCE_GATE,
                Items.CHERRY_PRESSURE_PLATE, Items.CHERRY_BUTTON, Items.CHERRY_BOAT, ModItems.CHERRY_CABINET.get());
		salvagePlankFromFurniture(holderGetter, output, WoodType.PALE_OAK,
				Items.PALE_OAK_PLANKS, Items.PALE_OAK_DOOR, Items.PALE_OAK_TRAPDOOR, Items.PALE_OAK_SIGN, Items.PALE_OAK_HANGING_SIGN, Items.PALE_OAK_FENCE, Items.PALE_OAK_FENCE_GATE,
				Items.PALE_OAK_PRESSURE_PLATE, Items.PALE_OAK_BUTTON, Items.PALE_OAK_BOAT, ModItems.PALE_OAK_CABINET.get());
		salvagePlankFromFurniture(holderGetter, output, WoodType.POPLAR,
			Items.POPLAR_PLANKS, Items.POPLAR_DOOR, Items.POPLAR_TRAPDOOR, Items.POPLAR_SIGN, Items.POPLAR_HANGING_SIGN, Items.POPLAR_FENCE, Items.POPLAR_FENCE_GATE,
			Items.POPLAR_PRESSURE_PLATE, Items.POPLAR_BUTTON, Items.POPLAR_BOAT, ModItems.POPLAR_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.BAMBOO,
                Items.BAMBOO_PLANKS, Items.BAMBOO_DOOR, Items.BAMBOO_TRAPDOOR, Items.BAMBOO_SIGN, Items.BAMBOO_HANGING_SIGN, Items.BAMBOO_FENCE, Items.BAMBOO_FENCE_GATE,
                Items.BAMBOO_PRESSURE_PLATE, Items.BAMBOO_BUTTON, Items.BAMBOO_RAFT, ModItems.BAMBOO_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.CRIMSON,
                Items.CRIMSON_PLANKS, Items.CRIMSON_DOOR, Items.CRIMSON_TRAPDOOR, Items.CRIMSON_SIGN, Items.CRIMSON_HANGING_SIGN, Items.CRIMSON_FENCE, Items.CRIMSON_FENCE_GATE,
                Items.CRIMSON_PRESSURE_PLATE, Items.CRIMSON_BUTTON, ModItems.CRIMSON_CABINET.get());
        salvagePlankFromFurniture(holderGetter, output, WoodType.WARPED,
                Items.WARPED_PLANKS, Items.WARPED_DOOR, Items.WARPED_TRAPDOOR, Items.WARPED_SIGN, Items.WARPED_HANGING_SIGN, Items.WARPED_FENCE, Items.WARPED_FENCE_GATE,
                Items.WARPED_PRESSURE_PLATE, Items.WARPED_BUTTON, ModItems.WARPED_CABINET.get());
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.WOODEN_BASKET.get()), axes, ModItems.CANVAS.get())
                .addResult(Items.STICK)
                .saveToFD(output);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(ModItems.BAMBOO_BASKET.get()), axes, ModItems.CANVAS.get())
                .addResult(Items.BAMBOO)
                .saveToFD(output);
    }

	private static void diggingSediments(HolderGetter<Item> holderGetter, RecipeOutput output) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CLAY), new ItemAbilityIngredient(ItemAbility.SHOVEL_DIG).toVanilla(), Items.CLAY_BALL, 4)
				.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.GRAVEL), new ItemAbilityIngredient(ItemAbility.SHOVEL_DIG).toVanilla(), Items.GRAVEL, 1)
				.addResultWithChance(Items.FLINT, 0.1F)
				.saveToFD(output);
	}

	private static void salvagingUsingShears(HolderGetter<Item> holderGetter, RecipeOutput output) {
		Ingredient shears = matchesTool(holderGetter, ItemAbility.SHEARS_DIG, ConventionalItemTags.SHEAR_TOOLS);
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.SADDLE), shears, Items.LEATHER, 2)
                .addResultWithChance(Items.IRON_NUGGET, 0.5F, 2)
                .save(output, salvagingRecipe("saddle"));
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.LEATHER_HORSE_ARMOR), shears, Items.LEATHER, 2)
                .save(output, salvagingRecipe("leather_horse_armor"));
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.LEATHER_HELMET, Items.LEATHER_CHESTPLATE, Items.LEATHER_LEGGINGS, Items.LEATHER_BOOTS), shears, Items.LEATHER, 1)
                .save(output, salvagingRecipe("leather_armor"));
    }

	private static void salvagingBlockFromVehicle(HolderGetter<Item> holderGetter, RecipeOutput output) {
		Ingredient hoes = matchesTool(holderGetter, ItemAbility.HOE_DIG, ItemTags.HOES);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CHEST_MINECART), hoes, Items.MINECART)
			.addResult(Items.CHEST)
			.addSound(SoundEvents.METAL.breakSound().get())
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.FURNACE_MINECART), hoes, Items.MINECART)
			.addResult(Items.FURNACE)
			.addSound(SoundEvents.METAL.breakSound().get())
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.HOPPER_MINECART), hoes, Items.MINECART)
			.addResult(Items.HOPPER)
			.addSound(SoundEvents.METAL.breakSound().get())
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.TNT_MINECART), hoes, Items.MINECART)
			.addResult(Items.TNT)
			.addSound(SoundEvents.METAL.breakSound().get())
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.OAK_CHEST_BOAT), hoes, Items.OAK_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.SPRUCE_CHEST_BOAT), hoes, Items.SPRUCE_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.BIRCH_CHEST_BOAT), hoes, Items.BIRCH_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.JUNGLE_CHEST_BOAT), hoes, Items.JUNGLE_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.ACACIA_CHEST_BOAT), hoes, Items.ACACIA_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.DARK_OAK_CHEST_BOAT), hoes, Items.DARK_OAK_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.MANGROVE_CHEST_BOAT), hoes, Items.MANGROVE_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.CHERRY_CHEST_BOAT), hoes, Items.CHERRY_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.PALE_OAK_CHEST_BOAT), hoes, Items.PALE_OAK_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.POPLAR_CHEST_BOAT), hoes, Items.POPLAR_BOAT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(Items.BAMBOO_CHEST_RAFT), hoes, Items.BAMBOO_RAFT)
			.addResult(Items.CHEST)
			.salvaging()
			.saveToFD(output);
	}

	/**
	 * Generates an axe-cutting recipe for wooded furniture items, with a chance to recover one plank of the given type.
	 */
    private static void salvagePlankFromFurniture(HolderGetter<Item> holderGetter, RecipeOutput output, WoodType woodType, ItemLike plank, ItemLike... furniture) {
        CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(furniture), matchesTool(holderGetter, ItemAbility.AXE_DIG, ItemTags.AXES), plank, 1, 0.75F)
                .save(output, ResourceKey.create(Registries.RECIPE, salvagingRecipe(woodType.name() + "_furniture")));
    }

	/**
	 * Generates an axe-stripping recipe for the pair of given logs, with custom sound and a Tree Bark result attached.
	 */
	private static void stripLogForBark(HolderGetter<Item> holderGetter, RecipeOutput output, ItemLike log, ItemLike strippedLog) {
		CuttingBoardRecipeBuilder.cuttingRecipe(Ingredient.of(log), new ItemAbilityIngredient(ItemAbility.AXE_STRIP).toVanilla(), strippedLog)
				.addResult(ModItems.TREE_BARK.get())
				.addSound(SoundEvents.AXE_STRIP)
				.saveToFD(output);
	}

	private static Ingredient matchesTool(HolderGetter<Item> holderGetter, ItemAbility toolAction, TagKey<Item> fallbackTag) {
		return DefaultCustomIngredients.any(new ItemAbilityIngredient(toolAction).toVanilla(), Ingredient.of(holderGetter.getOrThrow(fallbackTag)));
	}

	private static Identifier salvagingRecipe(String name) {
		return Identifier.fromNamespaceAndPath(FarmersDelight.MODID, "salvaging/" + name);
	}
}
