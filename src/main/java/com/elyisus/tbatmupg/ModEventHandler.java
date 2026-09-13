package com.elyisus.tbatmupg;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static com.elyisus.tbatmupg.tbatmupg.MODID;

@EventBusSubscriber(modid = MODID)
public class ModEventHandler {
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent.Client e) {
        DataGenerator g = e.getGenerator();
        PackOutput o = g.getPackOutput();
        g.addProvider(true, new RecipeGenerator.Runner(o, e.getLookupProvider()));
    }
}
