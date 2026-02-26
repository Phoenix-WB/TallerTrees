package com.pianistwb.tallertrees;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(TallerTrees.MODID)
public class TallerTrees
{
    public static final String MODID = "tallertrees";

    public TallerTrees(FMLJavaModLoadingContext context)
    {
        context.registerConfig(ModConfig.Type.COMMON, TreeConfig.SPEC);
    }

}
