package io.github.aorlov05.learningmod.datagen;

import io.github.aorlov05.learningmod.LearningMod;
import io.github.aorlov05.learningmod.blocks.ModBlocks;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.BlockTagsProvider;

import java.util.concurrent.CompletableFuture;

/**
 * Collection of blocks, item, entities that can be added
 */
public class ModBlockTagsProvider extends BlockTagsProvider {

    public ModBlockTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider, LearningMod.MODID);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .add(ModBlocks.getRK(ModBlocks.SAPPHIRE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.RAW_SAPPHIRE_BLOCK.get()))
                .add(ModBlocks.getRK(ModBlocks.SAPPHIRE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.SAPPHIRE_NETHER_ORE.get()))
                .add(ModBlocks.getRK(ModBlocks.SAPPHIRE_END_ORE.get()));

        tag(BlockTags.NEEDS_IRON_TOOL).add(ModBlocks.getRK(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get()));
        tag(BlockTags.NEEDS_DIAMOND_TOOL).add(ModBlocks.getRK(ModBlocks.SAPPHIRE_NETHER_ORE.get()));
        tag(Tags.Blocks.NEEDS_NETHERITE_TOOL).add(ModBlocks.getRK(ModBlocks.SAPPHIRE_END_ORE.get()));
    }
}
