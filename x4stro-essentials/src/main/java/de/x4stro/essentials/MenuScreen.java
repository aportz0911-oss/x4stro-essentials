package de.x4stro.essentials;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class MenuScreen extends Screen {
	private static final int PANEL_W = 260;
	private static final int PANEL_H = 190;

	private final Screen parent;

	public MenuScreen(Screen parent) {
		super(Text.literal("4xstro Essentials"));
		this.parent = parent;
	}

	@Override
	protected void init() {
		Config cfg = Config.get();
		int w = 220, h = 20;
		int x = this.width / 2 - w / 2;
		int y = this.height / 2 - PANEL_H / 2 + 45;

		addDrawableChild(ButtonWidget.builder(toggleLabel("Mod aktiv", cfg.enabled), b -> {
			cfg.enabled = !cfg.enabled;
			cfg.save();
			b.setMessage(toggleLabel("Mod aktiv", cfg.enabled));
		}).dimensions(x, y, w, h).build());

		addDrawableChild(ButtonWidget.builder(toggleLabel("InvSee-Keybind", cfg.invseeEnabled), b -> {
			cfg.invseeEnabled = !cfg.invseeEnabled;
			cfg.save();
			b.setMessage(toggleLabel("InvSee-Keybind", cfg.invseeEnabled));
		}).dimensions(x, y + 24, w, h).build());

		addDrawableChild(ButtonWidget.builder(Text.literal("Design wechseln"), b -> {
			cfg.theme = (cfg.theme + 1) % Theme.ALL.size();
			cfg.save();
		}).dimensions(x, y + 48, w, h).build());

		addDrawableChild(ButtonWidget.builder(Text.literal("Drop-Schutz (kommt als Nächstes)"), b -> {
		}).dimensions(x, y + 72, w, h).build());

		addDrawableChild(ButtonWidget.builder(Text.literal("Schließen"), b -> close())
			.dimensions(x, y + 100, w, h).build());
	}

	private static Text toggleLabel(String name, boolean on) {
		return Text.literal(name + ": " + (on ? "§aAN" : "§cAUS"));
	}

	@Override
	public void renderBackground(DrawContext ctx, int mouseX, int mouseY, float delta) {
		super.renderBackground(ctx, mouseX, mouseY, delta);

		Theme t = Theme.get(Config.get().theme);
		int px = this.width / 2 - PANEL_W / 2;
		int py = this.height / 2 - PANEL_H / 2;

		ctx.fill(px - 1, py - 1, px + PANEL_W + 1, py + PANEL_H + 1, t.border());
		ctx.fill(px, py, px + PANEL_W, py + PANEL_H, t.bg());

		ctx.drawCenteredTextWithShadow(this.textRenderer, Text.literal("4xstro Essentials"),
			this.width / 2, py + 12, t.accent());
		ctx.drawCenteredTextWithShadow(this.textRenderer, Text.literal("Design: " + t.name()),
			this.width / 2, py + 28, t.text());
	}

	@Override
	public void close() {
		if (this.client != null) this.client.setScreen(parent);
	}
}
