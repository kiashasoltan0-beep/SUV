package com.example.suv.modules;

import net.minecraft.client.Minecraft;

public class FpsModule extends Module {
    public FpsModule() { super("FPS", true); }

    @Override
    public void render(int w, int h) {
        Theme.label(mc, "FPS: " + Minecraft.getDebugFPS(), 4, 37);
    }
}
