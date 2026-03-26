package com.elyisus.tbatmupg;

import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import static com.elyisus.tbatmupg.tbatmupg.MODID;

@EventBusSubscriber(modid = MODID, bus = EventBusSubscriber.Bus.MOD)
public class ModEventHandler {
    @SubscribeEvent
    public static void onGatherData(GatherDataEvent e) {
        DataGenerator g = e.getGenerator();
        PackOutput o = g.getPackOutput();
        boolean iS = e.includeServer();
        g.addProvider(iS, new RecipeGenerator(o, e.getLookupProvider()));
    }
}
