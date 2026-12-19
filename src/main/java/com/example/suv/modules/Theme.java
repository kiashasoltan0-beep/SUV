package com.example.suv.modules;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;

/** SUV red & black theme. */
public class Theme {
    public static final int RED       = 0xFFE01B24;
    public static final int DARK_RED  = 0xFF8B0000;
    public static final int BLACK     = 0xFF000000;
    public static final int PANEL     = 0xAA0A0A0A;
    public static final int PANEL_ON  = 0xCCE01B24;
    public static final int WHITE     = 0xFFFFFFFF;

    /** Black panel with a red bar on the left and white text. Returns panel height. */
    public static int label(Minecraft mc, String text, int x, int y) {
        int w = mc.fontRendererObj.getStringWidth(text) + 8;
        Gui.drawRect(x, y, x + w, y + 11, PANEL);
        Gui.drawRect(x, y, x + 2, y + 11, RED);
        mc.fontRendererObj.drawStringWithShadow(text, x + 5, y + 2, WHITE);
        return 11;
    }

    /** Draws a rectangle outline. */
    public static void border(int x1, int y1, int x2, int y2, int color) {
        Gui.drawRect(x1, y1, x2, y1 + 1, color);
        Gui.drawRect(x1, y2 - 1, x2, y2, color);
        Gui.drawRect(x1, y1, x1 + 1, y2, color);
        Gui.drawRect(x2 - 1, y1, x2, y2, color);
    }
}
