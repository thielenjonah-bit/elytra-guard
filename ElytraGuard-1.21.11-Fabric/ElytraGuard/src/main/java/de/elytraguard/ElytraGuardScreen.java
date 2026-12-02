package de.elytraguard;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class ElytraGuardScreen extends Screen {
    private static final int PURPLE = 0xFFAA70FF;
    private static final int PANEL = 0xF0181822;
    private static final int MUTED = 0xFFB8B8C8;

    public ElytraGuardScreen() {
        super(Text.literal("ElytraGuard"));
    }

    @Override
    protected void init() {
        int centerX = width / 2;
        int top = height / 2 - 92;
        int buttonWidth = 230;

        addDrawableChild(ButtonWidget.builder(toggleText("Schutz insgesamt", GuardConfig.enabled), button -> {
            GuardConfig.enabled = !GuardConfig.enabled;
            GuardConfig.save();
            clearAndInit();
        }).dimensions(centerX - buttonWidth / 2, top + 44, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(toggleText("Drop-Schutz", GuardConfig.blockDropping), button -> {
            GuardConfig.blockDropping = !GuardConfig.blockDropping;
            GuardConfig.save();
            clearAndInit();
        }).dimensions(centerX - buttonWidth / 2, top + 70, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(toggleText("Armor-Stand-Schutz", GuardConfig.blockArmorStand), button -> {
            GuardConfig.blockArmorStand = !GuardConfig.blockArmorStand;
            GuardConfig.save();
            clearAndInit();
        }).dimensions(centerX - buttonWidth / 2, top + 96, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(Text.literal("Schließen"), button -> close())
                .dimensions(centerX - 70, top + 132, 140, 20).build());
    }

    private static Text toggleText(String name, boolean value) {
        return Text.literal(name + ": " + (value ? "AN" : "AUS"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x99000000);

        int panelWidth = 310;
        int panelHeight = 210;
        int left = width / 2 - panelWidth / 2;
        int top = height / 2 - panelHeight / 2;

        context.fill(left, top, left + panelWidth, top + panelHeight, PANEL);
        context.fill(left, top, left + panelWidth, top + 3, PURPLE);
        context.drawCenteredTextWithShadow(textRenderer, "ELYTRAGUARD", width / 2, top + 14, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, "ELYTRA-SCHUTZ  •  1.21.11", width / 2, top + 29, PURPLE);
        context.drawCenteredTextWithShadow(textRenderer,
                "Deine Elytra bleibt im Inventar sicher.", width / 2, top + 181, MUTED);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
