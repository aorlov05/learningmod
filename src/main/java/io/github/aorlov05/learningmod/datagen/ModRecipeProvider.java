package io.github.aorlov05.learningmod.datagen;

import io.github.aorlov05.learningmod.LearningMod;
import io.github.aorlov05.learningmod.blocks.ModBlocks;
import io.github.aorlov05.learningmod.items.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.ItemLike;

import java.util.List;

/**
 * RecipeProvider now takes in BootstrapContext, so it's a registry bootstrap
  */
public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(BootstrapContext<Recipe<?>> recipeOutput, BootstrapContext<Advancement> advancementOutput) {
        // Save recipes to mod namespace instead of vanilla
        super(recipeOutput, advancementOutput, LearningMod.MODID);
    }

    @Override
    protected void buildRecipes() {
        shaped(RecipeCategory.BUILDING_BLOCKS, ModBlocks.SAPPHIRE_BLOCK.get())
                .pattern("AAA")
                .pattern("AAA")
                .pattern("AAA")
                .define('A', ModItems.SAPPHIRE.get())
                .unlockedBy(getHasName(ModItems.SAPPHIRE.get()), has(ModItems.SAPPHIRE.get()))
                .group("sapphire")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.SAPPHIRE.get(), 9)
                .requires(ModBlocks.SAPPHIRE_BLOCK.get())
                .unlockedBy(getHasName(ModBlocks.SAPPHIRE_BLOCK.get()), has(ModBlocks.SAPPHIRE_BLOCK.get()))
                .group("sapphire")
                .save(output);

        shapeless(RecipeCategory.MISC, ModItems.SAPPHIRE.get(), 18)
                .requires(ModBlocks.SAPPHIRE_BLOCK.get())
                .requires(Items.BLAZE_POWDER)
                .unlockedBy(getHasName(ModBlocks.SAPPHIRE_BLOCK.get()), has(ModBlocks.SAPPHIRE_BLOCK.get()))
                .group("sapphire")
                .save(output, "sapphire_from_blaze_powder");

        // Raw sapphire and every sapphire ore smelt into a sapphire
        List<ItemLike> sapphireSmeltables = List.of(ModItems.RAW_SAPPHIRE, ModBlocks.SAPPHIRE_ORE,
                ModBlocks.SAPPHIRE_DEEPSLATE_ORE, ModBlocks.SAPPHIRE_NETHER_ORE, ModBlocks.SAPPHIRE_END_ORE);

        oreSmelting(sapphireSmeltables, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.SAPPHIRE.get(),
                0.7f, 200, "sapphire");
        oreBlasting(sapphireSmeltables, RecipeCategory.MISC, CookingBookCategory.MISC, ModItems.SAPPHIRE.get(),
                0.7f, 100, "sapphire");
    }
}
