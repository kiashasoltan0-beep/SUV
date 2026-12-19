package com.example.suv;

import com.example.suv.modules.ModuleManager;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;

@Mod(modid = SUV.MODID, name = "SUV", version = "1.0",
        clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public class SUV {
    public static final String MODID = "suv";

    @EventHandler
    public void init(FMLInitializationEvent event) {
        ModuleManager.init();
    }
}
