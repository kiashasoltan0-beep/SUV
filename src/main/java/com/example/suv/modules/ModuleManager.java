package com.example.suv.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.settings.KeyBinding;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {
    private static final List<Module> MODULES = new ArrayList<>();
    private static boolean hudVisible = true;

    private static final KeyBinding KEY_HUD = new KeyBinding("Toggle HUD", Keyboard.KEY_H, "SUV");

    public static void init() {
        ClientRegistry.registerKeyBinding(KEY_HUD);

        MODULES.add(new WatermarkModule());
        MODULES.add(new CpsModule());
        MODULES.add(new KeyStrokesModule());
        MODULES.add(new ArmorHudModule());
        MODULES.add(new FpsModule());
        MODULES.add(new ZoomModule());
        MODULES.add(new FullbrightModule());

        MinecraftForge.EVENT_BUS.register(new ModuleManager());
        for (Module m : MODULES) {
            MinecraftForge.EVENT_BUS.register(m);
        }
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        if (KEY_HUD.isPressed()) hudVisible = !hudVisible;
        for (Module m : MODULES) m.tick();
    }

    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Post event) {
        if (event.type != RenderGameOverlayEvent.ElementType.ALL) return;
        if (!hudVisible) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.gameSettings.showDebugInfo) return;
        ScaledResolution sr = new ScaledResolution(mc);
        for (Module m : MODULES) {
            if (m.isEnabled()) m.render(sr.getScaledWidth(), sr.getScaledHeight());
        }
    }
}
