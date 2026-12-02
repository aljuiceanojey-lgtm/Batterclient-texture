package com.toolvision;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ConfigScreen extends Screen {
    private final Screen parent;

    public ConfigScreen(Screen parent) {
        super(Text.literal("ToolVision Settings"));
        this.parent = parent;
    }

    private static Text onOff(String name, boolean v) {
        return Text.literal(name + ": " + (v ? "ON" : "OFF"));
    }

    private static Text factor(int f) {
        return Text.literal("Swing slowdown: " + f + "x (click to change)");
    }

    @Override
    protected void init() {
        ToolVisionConfig c = ToolVisionConfig.get();
        int x = this.width / 2 - 110;
        int y = 40;

        this.addDrawableChild(ButtonWidget.builder(onOff("Mod enabled", c.enabled), b -> {
            c.enabled = !c.enabled;
            b.setMessage(onOff("Mod enabled", c.enabled));
        }).dimensions(x, y, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(onOff("Hide hand", c.hideHand), b -> {
            c.hideHand = !c.hideHand;
            b.setMessage(onOff("Hide hand", c.hideHand));
        }).dimensions(x, y + 24, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(onOff("Slow swing", c.slowSwing), b -> {
            c.slowSwing = !c.slowSwing;
            b.setMessage(onOff("Slow swing", c.slowSwing));
        }).dimensions(x, y + 48, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(factor(c.slowFactor), b -> {
            c.slowFactor = c.slowFactor >= 10 ? 1 : c.slowFactor + 1;
            b.setMessage(factor(c.slowFactor));
        }).dimensions(x, y + 72, 220, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Done"), b -> this.close())
                .dimensions(x, y + 108, 220, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, 15, 0xFFFFFFFF);
    }

    @Override
    public void removed() {
        ToolVisionConfig.save();
    }

    @Override
    public void close() {
        if (this.client != null) this.client.setScreen(parent);
    }
}
