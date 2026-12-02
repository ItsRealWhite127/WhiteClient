package com.whiteclient.gui;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;
import net.minecraft.client.gui.DrawContext;
import com.whiteclient.WhiteClient;

public class WhiteGUI extends Screen {
    public WhiteGUI() {
        super(Text.literal("White Client"));
    }
    @Override
    protected void init() {
        int x = this.width / 2 - 100;
        int y = this.height / 2 - 60;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Hitbox: " + (WhiteClient.hitboxHack ? "ON" : "OFF")), b -> {
            WhiteClient.hitboxHack = !WhiteClient.hitboxHack;
            b.setMessage(Text.literal("Hitbox: " + (WhiteClient.hitboxHack ? "ON" : "OFF")));
        }).dimensions(x, y, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("KillAura: " + (WhiteClient.killAura ? "ON" : "OFF")), b -> {
            WhiteClient.killAura = !WhiteClient.killAura;
            b.setMessage(Text.literal("KillAura: " + (WhiteClient.killAura ? "ON" : "OFF")));
        }).dimensions(x, y + 25, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("AutoClicker: " + (WhiteClient.autoClicker ? "ON" : "OFF")), b -> {
            WhiteClient.autoClicker = !WhiteClient.autoClicker;
            b.setMessage(Text.literal("AutoClicker: " + (WhiteClient.autoClicker ? "ON" : "OFF")));
        }).dimensions(x, y + 50, 200, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("AutoSprint: " + (WhiteClient.autoSprint ? "ON" : "OFF")), b -> {
            WhiteClient.autoSprint = !WhiteClient.autoSprint;
            b.setMessage(Text.literal("AutoSprint: " + (WhiteClient.autoSprint ? "ON" : "OFF")));
        }).dimensions(x, y + 75, 200, 20).build());
    }
    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xDDFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, "WHITE CLIENT", this.width / 2, 30, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }
    @Override
    public boolean shouldPause() {
        return false;
    }
}
