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
        int x = this.width / 2;
        int y = this.height / 2;
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Combat"), button -> {}).dimensions(x - 100, y - 40, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Hitbox: " + (WhiteClient.hitboxHack ? "ON" : "OFF")), b -> {
            WhiteClient.hitboxHack = !WhiteClient.hitboxHack;
            b.setMessage(Text.literal("Hitbox: " + (WhiteClient.hitboxHack ? "ON" : "OFF")));
        }).dimensions(x - 100, y - 10, 200, 20).build());
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Render"), button -> {}).dimensions(x - 100, y + 20, 200, 20).build());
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
