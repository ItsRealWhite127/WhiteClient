package com.whiteclient.gui;

import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import com.whiteclient.WhiteClient;

public class WhiteGUI extends Screen {
    private int category = 0; // 0: Combat, 1: Movement, 2: Render

    public WhiteGUI() {
        super(Text.literal("White Client"));
    }

    @Override
    protected void init() {
        this.clearChildren();
        int startX = this.width / 2 - 200;
        int startY = this.height / 2 - 100;

        // التبويبات (Categories)
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Combat"), b -> { category = 0; this.init(); })
            .dimensions(startX, startY, 80, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Movement"), b -> { category = 1; this.init(); })
            .dimensions(startX + 85, startY, 80, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Render"), b -> { category = 2; this.init(); })
            .dimensions(startX + 170, startY, 80, 20).build());

        int y = startY + 30;

        // أزرار الكومبات
        if (category == 0) {
            addModule(x(startX), y, "Hitbox", WhiteClient.hitboxHack, () -> WhiteClient.hitboxHack = !WhiteClient.hitboxHack);
            addModule(x(startX), y + 25, "KillAura", WhiteClient.killAura, () -> WhiteClient.killAura = !WhiteClient.killAura);
            addModule(x(startX), y + 50, "AutoClicker", WhiteClient.autoClicker, () -> WhiteClient.autoClicker = !WhiteClient.autoClicker);
            addModule(x(startX), y + 75, "Criticals", WhiteClient.criticals, () -> WhiteClient.criticals = !WhiteClient.criticals);
            addModule(x(startX), y + 100, "Reach", WhiteClient.reachHack, () -> WhiteClient.reachHack = !WhiteClient.reachHack);
        }
        // أزرار الحركة
        else if (category == 1) {
            addModule(x(startX), y, "Speed", WhiteClient.speedHack, () -> WhiteClient.speedHack = !WhiteClient.speedHack);
            addModule(x(startX), y + 25, "Fly", WhiteClient.flyHack, () -> WhiteClient.flyHack = !WhiteClient.flyHack);
            addModule(x(startX), y + 50, "NoFall", WhiteClient.noFall, () -> WhiteClient.noFall = !WhiteClient.noFall);
            addModule(x(startX), y + 75, "AutoSprint", WhiteClient.autoSprint, () -> WhiteClient.autoSprint = !WhiteClient.autoSprint);
        }
        // أزرار الريندر
        else if (category == 2) {
            addModule(x(startX), y, "ESP", WhiteClient.esp, () -> WhiteClient.esp = !WhiteClient.esp);
            addModule(x(startX), y + 25, "ESP Player", WhiteClient.espPlayer, () -> WhiteClient.espPlayer = !WhiteClient.espPlayer);
            addModule(x(startX), y + 50, "AutoTotem", WhiteClient.autoTotem, () -> WhiteClient.autoTotem = !WhiteClient.autoTotem);
        }
    }

    private int x(int startX) { return startX; }

    private void addModule(int x, int y, String name, boolean state, Runnable toggle) {
        this.addDrawableChild(ButtonWidget.builder(Text.literal(name + ": " + (state ? "ON" : "OFF")), b -> {
            toggle.run();
            this.init();
        }).dimensions(x, y, 150, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // خلفية بيضاء
        context.fill(0, 0, this.width, this.height, 0xDDFFFFFF);
        // عنوان
        context.drawCenteredTextWithShadow(this.textRenderer, "WHITE CLIENT", this.width / 2, 30, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
