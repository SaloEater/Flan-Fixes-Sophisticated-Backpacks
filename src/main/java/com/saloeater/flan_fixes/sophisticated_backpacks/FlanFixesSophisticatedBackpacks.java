package com.saloeater.flan_fixes.sophisticated_backpacks;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(FlanFixesSophisticatedBackpacks.MODID)
public class FlanFixesSophisticatedBackpacks
{
    public static final String MODID = "flan_fixes_sophisticated_backpacks";

    public FlanFixesSophisticatedBackpacks( )
    {
        var forgeBus = MinecraftForge.EVENT_BUS;
        forgeBus.register(this);
    }
}
