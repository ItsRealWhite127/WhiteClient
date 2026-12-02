package com.whiteclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Hand;
import org.lwjgl.glfw.GLFW;
import com.whiteclient.gui.WhiteGUI;

public class WhiteClient implements ClientModInitializer {
    public static KeyBinding openGui;
    public static boolean hitboxHack = false;
    public static boolean killAura = false;
    public static boolean autoClicker = false;
    public static boolean autoSprint = false;

    @Override
    public void onInitializeClient() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding("key.whiteclient.open", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, "category.whiteclient"));
        
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGui.wasPressed() && client.currentScreen == null) {
                client.setScreen(new WhiteGUI());
            }
            
            if (client.player != null && client.world != null) {
                if (killAura) {
                    for (Entity entity : client.world.getEntities()) {
                        if (entity instanceof LivingEntity && entity != client.player && entity.isAlive()) {
                            if (client.player.distanceTo(entity) <= 3.0f) {
                                client.interactionManager.attackEntity(client.player, entity);
                                client.player.swingHand(Hand.MAIN_HAND);
                                break;
                            }
                        }
                    }
                }
                if (autoClicker && client.options.attackKey.isPressed()) {
                    if (client.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult) { client.interactionManager.attackEntity(client.player, ((net.minecraft.util.hit.EntityHitResult)client.crosshairTarget).getEntity()); }
                }
                if (autoSprint && client.player.isOnGround() && client.player.forwardSpeed > 0) {
                    client.player.setSprinting(true);
                }
            }
        });
    }
}
