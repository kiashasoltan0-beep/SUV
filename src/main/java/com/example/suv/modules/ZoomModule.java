package com.example.suv.modules;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.EntityViewRenderEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;

/** Hold the zoom key (default C) to zoom in. Pure view change, like OptiFine zoom. */
public class ZoomModule extends Module {
    private final KeyBinding key = new KeyBinding("Zoom (hold)", Keyboard.KEY_C, "SUV");
    private boolean zooming = false;
    private boolean prevSmooth = false;

    public ZoomModule() {
        super("Zoom", true);
        ClientRegistry.registerKeyBinding(key);
    }

    @Override
    public void tick() {
        boolean now = isEnabled() && key.isKeyDown() && mc.currentScreen == null;
        if (now && !zooming) {
            prevSmooth = mc.gameSettings.smoothCamera;
            mc.gameSettings.smoothCamera = true;
        } else if (!now && zooming) {
            mc.gameSettings.smoothCamera = prevSmooth;
        }
        zooming = now;
    }

    @SubscribeEvent
    public void onFov(EntityViewRenderEvent.FOVModifier e) {
        if (zooming) e.setFOV(e.getFOV() / 4.0f);
    }
}
