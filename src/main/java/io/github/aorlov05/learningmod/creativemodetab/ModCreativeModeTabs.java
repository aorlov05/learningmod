package io.github.aorlov05.learningmod.creativemodetab;

import io.github.aorlov05.learningmod.LearningMod;
import io.github.aorlov05.learningmod.blocks.ModBlocks;
import io.github.aorlov05.learningmod.items.ModItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, LearningMod.MODID);

    public static final Supplier<CreativeModeTab> SAPPHIRE_ITEMS_TAB = CREATIVE_MODE_TABS.register(
            "sapphire_items_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + LearningMod.MODID + ".sapphire_items"))
                    .icon(() -> new ItemStack(ModItems.SAPPHIRE.get()))
                    .displayItems((_, output) -> {
                        output.accept(ModItems.SAPPHIRE.get());
                        output.accept(ModItems.RAW_SAPPHIRE.get());
                        output.accept(ModItems.METAL_DETECTOR.get());
                    })
                    .build());

    public static final Supplier<CreativeModeTab> SAPPHIRE_BLOCKS_TAB = CREATIVE_MODE_TABS.register(
            "sapphire_blocks_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + LearningMod.MODID + ".sapphire_blocks"))
                    .icon(() -> new ItemStack(ModBlocks.SAPPHIRE_BLOCK.get()))
                    .withTabsBefore(Identifier.fromNamespaceAndPath(LearningMod.MODID, "sapphire_items_tab"))
                    .displayItems(((_, output) -> {
                        output.accept(ModBlocks.RAW_SAPPHIRE_BLOCK.get());
                        output.accept(ModBlocks.SAPPHIRE_BLOCK.get());

                        output.accept(ModBlocks.SAPPHIRE_ORE.get());
                        output.accept(ModBlocks.SAPPHIRE_DEEPSLATE_ORE.get());
                        output.accept(ModBlocks.SAPPHIRE_NETHER_ORE.get());
                        output.accept(ModBlocks.SAPPHIRE_END_ORE.get());
                    }))
                    .build());

    public static void register(IEventBus iEventBus) {
        CREATIVE_MODE_TABS.register(iEventBus);
    }

}
