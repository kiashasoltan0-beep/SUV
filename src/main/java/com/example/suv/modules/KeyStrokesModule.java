package com.example.suv.modules;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class KeyStrokesModule extends Module {
    private static final int SIZE = 22;
    private static final int GAP = 2;

    public KeyStrokesModule() { super("KeyStrokes", true); }

    private boolean down(KeyBinding kb) {
        int code = kb.getKeyCode();
        return code < 0 ? Mouse.isButtonDown(code + 100) : Keyboard.isKeyDown(code);
    }

    private void box(int x, int y, int bw, int bh, String label, boolean pressed) {
        Gui.drawRect(x, y, x + bw, y + bh, pressed ? Theme.PANEL_ON : Theme.PANEL);
        Theme.border(x, y, x + bw, y + bh, pressed ? Theme.WHITE : Theme.RED);
        int tx = x + (bw - mc.fontRendererObj.getStringWidth(label)) / 2;
        int ty = y + (bh - 8) / 2;
        mc.fontRendererObj.drawStringWithShadow(label, tx, ty, Theme.WHITE);
    }

    @Override
    public void render(int w, int h) {
        int x0 = 4, y0 = 54;
        int step = SIZE + GAP;
        box(x0 + step, y0, SIZE, SIZE, "W", down(mc.gameSettings.keyBindForward));
        box(x0, y0 + step, SIZE, SIZE, "A", down(mc.gameSettings.keyBindLeft));
        box(x0 + step, y0 + step, SIZE, SIZE, "S", down(mc.gameSettings.keyBindBack));
        box(x0 + step * 2, y0 + step, SIZE, SIZE, "D", down(mc.gameSettings.keyBindRight));
        int half = (SIZE * 3 + GAP) / 2 - 1;
        box(x0, y0 + step * 2, half, SIZE, "LMB", down(mc.gameSettings.keyBindAttack));
        box(x0 + half + GAP, y0 + step * 2, half, SIZE, "RMB", down(mc.gameSettings.keyBindUseItem));
        box(x0, y0 + step * 3, SIZE * 3 + GAP * 2, 14, "SPACE", down(mc.gameSettings.keyBindJump));
    }
}
