package io.github.aorlov05.learningmod;

import io.github.aorlov05.learningmod.datagen.LearningModProvider;
import io.github.aorlov05.learningmod.datagen.ModBlockLootTableProvider;
import io.github.aorlov05.learningmod.datagen.ModBlockTagsProvider;
import io.github.aorlov05.learningmod.datagen.ModRecipeProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.data.event.GatherDataRegistryEntriesEvent;

@EventBusSubscriber(modid = LearningMod.MODID)
public class LearningDataGen {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(LearningModProvider::new);
        event.createProvider(ModBlockTagsProvider::new);
    }

    // Loot tables are registry entries in 26.3, so they're gathered here rather than via createProvider
    @SubscribeEvent
    public static void gatherRegistryEntries(GatherDataRegistryEntriesEvent event) {
        event.lootTable(new LootTableProvider.SubProviderEntry(
                ModBlockLootTableProvider::new, LootContextParamSets.BLOCK))
                .recipe(ModRecipeProvider::new);
    }

}
