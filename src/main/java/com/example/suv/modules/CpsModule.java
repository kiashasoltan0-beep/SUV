package com.example.suv.modules;

import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

import java.util.LinkedList;

public class CpsModule extends Module {
    private final LinkedList<Long> left = new LinkedList<>();
    private final LinkedList<Long> right = new LinkedList<>();

    public CpsModule() { super("CPS", true); }

    @SubscribeEvent
    public void onMouse(MouseEvent e) {
        if (!e.buttonstate) return;
        if (e.button == 0) left.add(System.currentTimeMillis());
        else if (e.button == 1) right.add(System.currentTimeMillis());
    }

    private int count(LinkedList<Long> list) {
        long now = System.currentTimeMillis();
        while (!list.isEmpty() && now - list.getFirst() > 1000) list.removeFirst();
        return list.size();
    }

    @Override
    public void render(int w, int h) {
        Theme.label(mc, "CPS: " + count(left) + " | " + count(right), 4, 24);
    }
}
