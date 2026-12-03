package com.whiteclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.lwjgl.glfw.GLFW;
import com.whiteclient.gui.WhiteGUI;

public class WhiteClient implements ClientModInitializer {
    // تهيئة الموديولات
    // تهيئة الموديولات
    public static KeyBinding openGui;
    public static boolean hitboxHack = false;
    public static boolean killAura = false;
    public static boolean autoClicker = false;
    public static boolean autoSprint = false;
    public static boolean speedHack = false;
    public static boolean flyHack = false;
    public static boolean noFall = false;
    public static boolean esp = false;
    public static boolean reachHack = false;
    public static boolean autoTotem = false;
    public static boolean espPlayer = false;
    public static boolean criticals = false;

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
                            if (client.player.distanceTo(entity) <= 3.0f + (reachHack ? 2.0f : 0)) {
                                client.interactionManager.attackEntity(client.player, entity);
                                client.player.swingHand(Hand.MAIN_HAND);
                                break;package com.whiteclient;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.util.Identifier;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.EntityHitResult;
import org.lwjgl.glfw.GLFW;
import com.whiteclient.gui.WhiteGUI;

public class WhiteClient implements ClientModInitializer {
    // تهيئة الموديولات
    // تهيئة الموديولات
    public static KeyBinding openGui;
    public static boolean hitboxHack = false;
    public static boolean killAura = false;
    public static boolean autoClicker = false;
    public static boolean autoSprint = false;
    public static boolean speedHack = false;
    public static boolean flyHack = false;
    public static boolean noFall = false;
    public static boolean esp = false;
    public static boolean reachHack = false;
    public static boolean autoTotem = false;
    public static boolean espPlayer = false;
    public static boolean criticals = false;

    @Override
    public void onInitializeClient() {
        KeyBinding.Category category =
            KeyBinding.Category.create(Identifier.of("whiteclient", "main"));

        openGui = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.whiteclient.open",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                category
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (openGui.wasPressed() && client.currentScreen == null) {
                client.setScreen(new WhiteGUI());
            }

            if (client.player != null && client.world != null) {
                if (autoSprint && client.player.isOnGround()
                        && client.player.forwardSpeed > 0) {
                    client.player.setSprinting(true);
                }

                if (speedHack && client.player.isOnGround()) {
                    client.player.setVelocity(
                        client.player.getVelocity().x * 1.3,
                        client.player.getVelocity().y,
                        client.player.getVelocity().z * 1.3
                    );
                }

                if (noFall) {
                    client.player.fallDistance = 0;
                }

                if (autoTotem) {
                    for (int i = 0; i < 9; i++) {
                        if (client.player.getInventory().getStack(i).getItem()
                                == Items.TOTEM_OF_UNDYING) {
                            client.player.getInventory().setSelectedSlot(i);
                            break;
                        }
                    }
                }

                if (killAura) {
                    for (Entity entity : client.world.getEntities()) {
                        if (entity instanceof LivingEntity && entity != client.player && entity.isAlive()) {
                            if (client.player.distanceTo(entity) <= 3.0f + (reachHack ? 2.0f : 0)) {
                                client.interactionManager.attackEntity(client.player, entity);
                                client.player.swingHand(Hand.MAIN_HAND);
                                break;
                            }
                        }
                    }
                }

                if (autoClicker && client.options.attackKey.isPressed()) {
                    if (client.crosshairTarget instanceof EntityHitResult) {
                        client.interactionManager.attackEntity(client.player, ((EntityHitResult)client.crosshairTarget).getEntity());
                    }
                }

                if (flyHack) {
                    client.player.setVelocity(client.player.getVelocity().x, 0.5, client.player.getVelocity().z);
                    client.player.fallDistance = 0;
                }

                if (criticals && client.player.isOnGround() && client.options.jumpKey.isPressed()) {
                    client.player.addVelocity(0, 0.1, 0);
                }
            }
        });
    }
}
