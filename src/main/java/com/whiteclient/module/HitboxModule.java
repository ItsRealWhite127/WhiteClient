package com.whiteclient.module;

import com.whiteclient.WhiteClient;
import org.lwjgl.glfw.GLFW;

public class HitboxModule extends Module {
    public double expand = 0.5;

    public HitboxModule() {
        super("Hitbox", "Combat", GLFW.GLFW_KEY_H);
    }

    @Override
    public void onToggle() {
        WhiteClient.hitboxHack = this.toggled;
    }
}
