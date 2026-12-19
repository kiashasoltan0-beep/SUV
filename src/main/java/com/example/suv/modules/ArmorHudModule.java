package com.example.suv.modules;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.item.ItemStack;

public class ArmorHudModule extends Module {
    public ArmorHudModule() { super("ArmorHUD", true); }

    @Override
    public void render(int w, int h) {
        if (mc.thePlayer == null) return;
        int x = w - 22;
        int y = h / 2 - 40;

        Gui.drawRect(x - 3, y - 3, x + 19, y + 18 * 4 + 26, Theme.PANEL);
        Gui.drawRect(x - 3, y - 3, x - 1, y + 18 * 4 + 26, Theme.RED);

        GlStateManager.pushMatrix();
        RenderHelper.enableGUIStandardItemLighting();

        // armorInventory: 3 = helmet ... 0 = boots
        for (int i = 3; i >= 0; i--) {
            ItemStack stack = mc.thePlayer.inventory.armorInventory[i];
            if (stack != null) {
                mc.getRenderItem().renderItemAndEffectIntoGUI(stack, x, y);
                mc.getRenderItem().renderItemOverlays(mc.fontRendererObj, stack, x, y);
            }
            y += 18;
        }

        ItemStack held = mc.thePlayer.getHeldItem();
        if (held != null) {
            mc.getRenderItem().renderItemAndEffectIntoGUI(held, x, y + 4);
            mc.getRenderItem().renderItemOverlays(mc.fontRendererObj, held, x, y + 4);
        }

        RenderHelper.disableStandardItemLighting();
        GlStateManager.popMatrix();
    }
}
