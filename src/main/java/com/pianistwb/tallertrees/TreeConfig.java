package com.pianistwb.tallertrees;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.config.ModConfigEvent;
import net.neoforged.neoforge.common.ModConfigSpec;

@EventBusSubscriber(modid = TallerTrees.MODID)
public class TreeConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();
    
    private static final ModConfigSpec.IntValue TREE_HEIGHT = BUILDER.comment("Added Tree Height").defineInRange("treeHeight", 2, 0, Integer.MAX_VALUE);

    static final ModConfigSpec SPEC = BUILDER.build();
    
    public static int treeHeight;
    
    @SubscribeEvent
    static void onLoad(final ModConfigEvent event) {
    	treeHeight = TREE_HEIGHT.get();
    }
}
