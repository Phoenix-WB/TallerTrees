package com.pianistwb.tallertrees.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.pianistwb.tallertrees.TreeConfig;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.trunkplacers.TrunkPlacer;

@Mixin(TrunkPlacer.class)
public class MixinTrunkPlacer {
	@Inject(at = @At("TAIL"), method = "Lnet/minecraft/world/level/levelgen/feature/trunkplacers/TrunkPlacer;getTreeHeight(Lnet/minecraft/util/RandomSource;)I", cancellable = true)
    public void getTreeHeight(RandomSource random, CallbackInfoReturnable<Integer> callback) {
		int originalTreeHeight = callback.getReturnValueI();
		
		if(originalTreeHeight <= 2) {
			return;
		}
		
		callback.setReturnValue(originalTreeHeight + TreeConfig.treeHeight);
    }
}
