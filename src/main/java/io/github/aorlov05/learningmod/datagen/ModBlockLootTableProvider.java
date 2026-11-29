package io.github.aorlov05.learningmod.datagen;

import io.github.aorlov05.learningmod.blocks.ModBlocks;
import io.github.aorlov05.learningmod.items.ModItems;
import net.minecraft.core.Holder;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.UniformContainerBase;
import net.minecraft.world.level.storage.loot.functions.ApplyBonusCount;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

import java.util.Set;

public class ModBlockLootTableProvider extends BlockLootSubProvider {

    public ModBlockLootTableProvider(Context output) {
        // Set of explosion-resistant items, enabled feature flags, and registry lookup
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), output);
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.SAPPHIRE_BLOCK.get());
        dropSelf(ModBlocks.RAW_SAPPHIRE_BLOCK.get());

        add(ModBlocks.SAPPHIRE_ORE.get(), block -> createOreDrop(block, ModItems.RAW_SAPPHIRE.get()));
        add(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get(), block -> createOreDrop(block, ModItems.RAW_SAPPHIRE.get()));
        add(ModBlocks.SAPPHIRE_NETHER_ORE.get(), block -> createMultipleOreDrops(
                block, ModItems.RAW_SAPPHIRE.get(), 4, 7));
        add(ModBlocks.SAPPHIRE_END_ORE.get(), block -> createMultipleOreDrops(
                block, ModItems.RAW_SAPPHIRE.get(), 5, 8));
    }

    protected LootTable.Builder createMultipleOreDrops(Block block, Item item, int min, int max) {
        return this.createSilkTouchDispatchTable(block, this.applyExplosionDecay(block,
                ((UniformContainerBase.Builder<?>) LootItem.lootTableItem(item)
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(min, max))))
                        .apply(ApplyBonusCount.addOreBonusCount(this.enchantments.getOrThrow(Enchantments.FORTUNE)))));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        // Get list of LearningMod blocks as iterator
        return ModBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
