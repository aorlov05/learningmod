package io.github.aorlov05.learningmod.datagen;

import io.github.aorlov05.learningmod.LearningMod;
import io.github.aorlov05.learningmod.blocks.ModBlocks;
import io.github.aorlov05.learningmod.items.ModItems;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.data.PackOutput;

public class LearningModProvider extends ModelProvider {

    public LearningModProvider(PackOutput output) {
        super(output, LearningMod.MODID);
    }

    @Override
    protected void registerModels(BlockModelGenerators blockModels, ItemModelGenerators itemModels) {
        itemModels.generateFlatItem(ModItems.SAPPHIRE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.RAW_SAPPHIRE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ModItems.METAL_DETECTOR.get(), ModelTemplates.FLAT_ITEM);

        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.RAW_SAPPHIRE_BLOCK.get());
        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get());
        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_NETHER_ORE.get());
        blockModels.createTrivialCube(ModBlocks.SAPPHIRE_END_ORE.get());
    }

}
