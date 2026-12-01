package io.github.aorlov05.learningmod.items;

import io.github.aorlov05.learningmod.LearningMod;
import io.github.aorlov05.learningmod.items.custom.MetalDetectorItem;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {

    // Create a Deferred Register to hold Items which will all be registered under the "learningmod" namespace
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(LearningMod.MODID);

    public static final DeferredItem<Item> SAPPHIRE = ITEMS.registerSimpleItem("sapphire");
    public static final DeferredItem<Item> RAW_SAPPHIRE = ITEMS.registerSimpleItem("raw_sapphire");

    public static final DeferredItem<Item> METAL_DETECTOR = ITEMS.registerItem("metal_detector",
            MetalDetectorItem::new, props -> props.durability(64).fireResistant());

    // Register the Deferred Register to the mod event bus so items get registered
    public static void register(IEventBus modEventBus) {
        ITEMS.register(modEventBus);
    }

}
