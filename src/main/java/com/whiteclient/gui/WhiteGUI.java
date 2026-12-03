package com.whiteclient.gui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import com.whiteclient.ModuleManager;
import com.whiteclient.module.Module;

import java.util.List;

public class WhiteGUI extends Screen {
    private int selectedCategory = 0;
    private final String[] categories = {"Combat", "Movement", "Render"};
    private Module selectedModule = null;

    public WhiteGUI() {
        super(Text.literal("White Client"));
    }

    @Override
    protected void init() {
        this.clearChildren();
        int startX = 20;
        int startY = 40;

        for (int i = 0; i < categories.length; i++) {
            final int index = i;
            this.addDrawableChild(ButtonWidget.builder(Text.literal(categories[i]), b -> {
                selectedCategory = index;
                selectedModule = null;
                this.init();
            }).dimensions(startX, startY + (i * 25), 100, 20).build());
        }

        int moduleY = startY;
        List<Module> mods = ModuleManager.modules;
        for (Module m : mods) {
            if (m.category.equals(categories[selectedCategory])) {
                this.addDrawableChild(ButtonWidget.builder(Text.literal(m.name + ": " + (m.toggled ? "ON" : "OFF")), b -> {
                    m.toggle();
                    b.setMessage(Text.literal(m.name + ": " + (m.toggled ? "ON" : "OFF")));
                }).dimensions(startX + 120, moduleY, 150, 20).build());

                this.addDrawableChild(ButtonWidget.builder(Text.literal("Settings"), b -> {
                    selectedModule = m;
                    this.init();
                }).dimensions(startX + 275, moduleY, 60, 20).build());

                moduleY += 25;
            }
        }

        if (selectedModule != null) {
            int setX = startX + 350;
            this.addDrawableChild(ButtonWidget.builder(Text.literal("+ " + selectedModule.name + " Value"), b -> {
                if (selectedModule instanceof com.whiteclient.module.HitboxModule) {
                    ((com.whiteclient.module.HitboxModule) selectedModule).expand += 0.1;
                } else if (selectedModule instanceof com.whiteclient.module.ReachModule) {
                    ((com.whiteclient.module.ReachModule) selectedModule).distance += 0.1;
                }
            }).dimensions(setX, startY, 120, 20).build());

            this.addDrawableChild(ButtonWidget.builder(Text.literal("- " + selectedModule.name + " Value"), b -> {
                if (selectedModule instanceof com.whiteclient.module.HitboxModule) {
                    ((com.whiteclient.module.HitboxModule) selectedModule).expand -= 0.1;
                } else if (selectedModule instanceof com.whiteclient.module.ReachModule) {
                    ((com.whiteclient.module.ReachModule) selectedModule).distance -= 0.1;
                }
            }).dimensions(setX, startY + 25, 120, 20).build());
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xDDFFFFFF); // خلفية بيضاء
        context.drawTextWithShadow(this.textRenderer, "WHITE CLIENT", 20, 20, 0xFFFFFF);
        
        if (selectedModule != null) {
            String info = "";
            if (selectedModule instanceof com.whiteclient.module.HitboxModule) info = "Expand: " + ((com.whiteclient.module.HitboxModule) selectedModule).expand;
            if (selectedModule instanceof com.whiteclient.module.ReachModule) info = "Distance: " + ((com.whiteclient.module.ReachModule) selectedModule).distance;
            context.drawTextWithShadow(this.textRenderer, info, 370, 90, 0xFFFFFF);
        }
        
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
