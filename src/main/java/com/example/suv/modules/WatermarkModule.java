package com.example.suv.modules;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

public class WatermarkModule extends Module {
    public WatermarkModule() { super("Watermark", true); }

    @Override
    public void render(int w, int h) {
        Gui.drawRect(4, 4, 56, 20, Theme.PANEL);
        Gui.drawRect(4, 18, 56, 20, Theme.RED);
        GlStateManager.pushMatrix();
        GlStateManager.translate(8, 7, 0);
        GlStateManager.scale(1.5f, 1.5f, 1f);
        mc.fontRendererObj.drawStringWithShadow("\u00a7lSUV", 0, 0, Theme.RED);
        GlStateManager.popMatrix();
    }
}
