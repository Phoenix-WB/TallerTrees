package com.pianistwb.tallertrees;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

@Mod.EventBusSubscriber(modid = TallerTrees.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class TreeConfig {
	private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();

	private static final ForgeConfigSpec.IntValue TREE_HEIGHT = BUILDER.comment("Added Tree Height")
			.defineInRange("treeHeight", 2, 0, Integer.MAX_VALUE);

	static final ForgeConfigSpec SPEC = BUILDER.build();

	public static int treeHeight;

	@SubscribeEvent
	static void onLoad(final ModConfigEvent event) {
		treeHeight = TREE_HEIGHT.get();
	}
}
