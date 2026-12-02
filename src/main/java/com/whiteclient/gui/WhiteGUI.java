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
        int y = this.height / 2 - 120;

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Hitbox: " + (WhiteClient.hitboxHack ? "ON" : "OFF")), b -> { WhiteClient.hitboxHack = !WhiteClient.hitboxHack; b.setMessage(Text.literal("Hitbox: " + (WhiteClient.hitboxHack ? "ON" : "OFF"))); }).dimensions(x, y, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("KillAura: " + (WhiteClient.killAura ? "ON" : "OFF")), b -> { WhiteClient.killAura = !WhiteClient.killAura; b.setMessage(Text.literal("KillAura: " + (WhiteClient.killAura ? "ON" : "OFF"))); }).dimensions(x, y + 25, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("AutoClicker: " + (WhiteClient.autoClicker ? "ON" : "OFF")), b -> { WhiteClient.autoClicker = !WhiteClient.autoClicker; b.setMessage(Text.literal("AutoClicker: " + (WhiteClient.autoClicker ? "ON" : "OFF"))); }).dimensions(x, y + 50, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("AutoSprint: " + (WhiteClient.autoSprint ? "ON" : "OFF")), b -> { WhiteClient.autoSprint = !WhiteClient.autoSprint; b.setMessage(Text.literal("AutoSprint: " + (WhiteClient.autoSprint ? "ON" : "OFF"))); }).dimensions(x, y + 75, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Speed: " + (WhiteClient.speedHack ? "ON" : "OFF")), b -> { WhiteClient.speedHack = !WhiteClient.speedHack; b.setMessage(Text.literal("Speed: " + (WhiteClient.speedHack ? "ON" : "OFF"))); }).dimensions(x, y + 100, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Fly: " + (WhiteClient.flyHack ? "ON" : "OFF")), b -> { WhiteClient.flyHack = !WhiteClient.flyHack; b.setMessage(Text.literal("Fly: " + (WhiteClient.flyHack ? "ON" : "OFF"))); }).dimensions(x, y + 125, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("NoFall: " + (WhiteClient.noFall ? "ON" : "OFF")), b -> { WhiteClient.noFall = !WhiteClient.noFall; b.setMessage(Text.literal("NoFall: " + (WhiteClient.noFall ? "ON" : "OFF"))); }).dimensions(x, y + 150, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Reach: " + (WhiteClient.reachHack ? "ON" : "OFF")), b -> { WhiteClient.reachHack = !WhiteClient.reachHack; b.setMessage(Text.literal("Reach: " + (WhiteClient.reachHack ? "ON" : "OFF"))); }).dimensions(x, y + 175, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("AutoTotem: " + (WhiteClient.autoTotem ? "ON" : "OFF")), b -> { WhiteClient.autoTotem = !WhiteClient.autoTotem; b.setMessage(Text.literal("AutoTotem: " + (WhiteClient.autoTotem ? "ON" : "OFF"))); }).dimensions(x, y + 200, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Criticals: " + (WhiteClient.criticals ? "ON" : "OFF")), b -> { WhiteClient.criticals = !WhiteClient.criticals; b.setMessage(Text.literal("Criticals: " + (WhiteClient.criticals ? "ON" : "OFF"))); }).dimensions(x, y + 225, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("ESP Player: " + (WhiteClient.espPlayer ? "ON" : "OFF")), b -> { WhiteClient.espPlayer = !WhiteClient.espPlayer; b.setMessage(Text.literal("ESP Player: " + (WhiteClient.espPlayer ? "ON" : "OFF"))); }).dimensions(x, y + 250, 200, 20).build());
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
