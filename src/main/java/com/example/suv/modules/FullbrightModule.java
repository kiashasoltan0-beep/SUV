package com.example.suv.modules;

import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import org.lwjgl.input.Keyboard;

/** Toggle with B. Only raises the gamma setting. */
public class FullbrightModule extends Module {
    private final KeyBinding key = new KeyBinding("Fullbright (toggle)", Keyboard.KEY_B, "SUV");
    private float savedGamma = 1.0f;

    public FullbrightModule() {
        super("Fullbright", false);
        ClientRegistry.registerKeyBinding(key);
    }

    @Override protected void onEnable() {
        savedGamma = mc.gameSettings.gammaSetting;
        mc.gameSettings.gammaSetting = 100.0f;
    }

    @Override protected void onDisable() {
        mc.gameSettings.gammaSetting = savedGamma;
    }

    @Override
    public void tick() {
        if (key.isPressed()) toggle();
    }
}
