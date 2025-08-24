package me.lukiiy.yazm;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.option.KeyBinding;
import org.lwjgl.input.Keyboard;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class YAZM implements ClientModInitializer {
    public static final Logger LOGGER = LoggerFactory.getLogger("yazm");

    public static Minecraft minecraft;
    public static KeyBinding zoomKey = new KeyBinding("Zoom", Keyboard.KEY_C);

    public static float zoom = 1;
    public static float smooth;
    public static boolean canScroll;
    public static float scrollZoom = 0;

    public static final float minZoom = .1f;
    public static final float maxZoom = 5f;

    @Override public void onInitializeClient() {
        Config config = new Config("yazm.properties", "Yet Another Zoom Mod");

        config.setIfAbsent("zoom", "2.0");
        config.setIfAbsent("smooth", "0.75");
        config.setIfAbsent("scroll", "true");

        zoom = clamp(.5f / config.getFloat("zoom"), minZoom, maxZoom);
        smooth = config.getFloat("smooth");
        canScroll = config.getBoolean("scroll");
    }

    public static float clamp(float value, float min, float max) {
        return Math.max(min, Math.min(max, value));
    }
}
