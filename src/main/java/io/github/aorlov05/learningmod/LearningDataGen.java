package io.github.aorlov05.learningmod;

import io.github.aorlov05.learningmod.datagen.LearningModProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

@EventBusSubscriber(modid = LearningMod.MODID)
public class LearningDataGen {

    @SubscribeEvent
    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(LearningModProvider::new);
    }

}
