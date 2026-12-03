package com.whiteclient.module;

import com.whiteclient.WhiteClient;
import org.lwjgl.glfw.GLFW;

public class FlyModule extends Module {
    public double speed = 0.5;

    public FlyModule() {
        super("Fly", "Movement", GLFW.GLFW_KEY_F);
    }

    @Override
    public void onToggle() {
        WhiteClient.flyHack = this.toggled;
    }
}
