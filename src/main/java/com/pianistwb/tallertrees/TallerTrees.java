package com.pianistwb.tallertrees;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(TallerTrees.MODID)
public class TallerTrees {
    public static final String MODID = "tallertrees";

    public TallerTrees(IEventBus modEventBus, ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.COMMON, TreeConfig.SPEC);
    }
}
