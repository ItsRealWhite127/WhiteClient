package com.whiteclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;
import com.whiteclient.gui.WhiteGUI;

public class WhiteClient implements ClientModInitializer {
    public static KeyBinding openGui;
    public static boolean hitboxHack = false;

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.whiteclient.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.whiteclient"));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGui.wasPressed() && client.currentScreen == null) {
                client.setScreen(new WhiteGUI());
            }
        });
    }
}
