package pl.limebomba.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.text.Text;
import pl.limebomba.license.LicenseManager;

public class LicenseScreen extends Screen {
    private final Screen parent;
    private TextFieldWidget licenseField;
    private Text statusText = Text.empty();

    private static final int LIME_DARK = 0xFF1A3D1A;
    private static final int LIME_MAIN = 0xFF7CFC00;
    private static final int LIME_LIGHT = 0xFFADFF2F;

    public LicenseScreen(Screen parent) {
        super(Text.literal("§a§lLimeBomba §r§e- Licencja"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        licenseField = new TextFieldWidget(this.textRenderer, this.width / 2 - 110, this.height / 2 - 5, 220, 22, Text.literal("Klucz"));
        licenseField.setMaxLength(29);
        licenseField.setPlaceholder(Text.literal("LIME-XXXXX-XXXXX-XXXXX-XXXXX"));
        this.addSelectableChild(licenseField);
        this.setInitialFocus(licenseField);

        this.addDrawableChild(ButtonWidget.builder(Text.literal("§a§lAktywuj Licencje"), button -> {
            if (LicenseManager.tryActivate(licenseField.getText())) {
                statusText = Text.literal("§a§l✓ Licencja aktywowana!");
                this.client.setScreen(parent);
            } else {
                statusText = Text.literal("§c✗ Nieprawidlowy klucz!");
            }
        }).dimensions(this.width / 2 - 110, this.height / 2 + 30, 220, 24).build());

        if (parent != null) {
            this.addDrawableChild(ButtonWidget.builder(Text.literal("Anuluj"), button -> this.client.setScreen(parent))
                    .dimensions(this.width / 2 - 110, this.height / 2 + 60, 220, 20).build());
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Limonkowe tlo
        context.fill(0, 0, this.width, this.height, LIME_DARK);

        for (int i = 0; i < this.height; i += 8) {
            int alpha = (int) (25 + Math.sin(i * 0.04) * 15);
            context.fill(0, i, this.width, i + 3, (alpha << 24) | 0x7CFC00);
        }

        int boxX = this.width / 2 - 140;
        int boxY = this.height / 2 - 90;
        int boxW = 280;
        int boxH = 200;

        // Cien
        context.fill(boxX + 4, boxY + 4, boxX + boxW + 4, boxY + boxH + 4, 0x88000000);
        // Tlo boxa
        context.fill(boxX, boxY, boxX + boxW, boxY + boxH, 0xFF0F2A0F);
        // Ramka limonkowa
        context.fill(boxX, boxY, boxX + boxW, boxY + 3, LIME_MAIN);
        context.fill(boxX, boxY + boxH - 3, boxX + boxW, boxY + boxH, LIME_MAIN);
        context.fill(boxX, boxY, boxX + 3, boxY + boxH, LIME_MAIN);
        context.fill(boxX + boxW - 3, boxY, boxX + boxW, boxY + boxH, LIME_MAIN);

        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, boxY + 18, LIME_LIGHT);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("§eWpisz swoj klucz licencyjny"), this.width / 2, boxY + 40, 0xFFFFFF);

        licenseField.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, statusText, this.width / 2, this.height / 2 + 95, 0xFFFFFF);
        context.drawCenteredTextWithShadow(this.textRenderer, Text.literal("§7Format: §aLIME-XXXXX-XXXXX-XXXXX-XXXXX"), this.width / 2, this.height - 25, 0xAAAAAA);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldCloseOnEsc() {
        return LicenseManager.isLicensed();
    }
}
