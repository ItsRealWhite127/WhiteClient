package com.whiteclient.module;

import com.whiteclient.WhiteClient;
import org.lwjgl.glfw.GLFW;

public class ReachModule extends Module {
    public double distance = 2.0;

    public ReachModule() {
        super("Reach", "Combat", GLFW.GLFW_KEY_R);
    }

    @Override
    public void onToggle() {
        WhiteClient.reachHack = this.toggled;
    }
}
