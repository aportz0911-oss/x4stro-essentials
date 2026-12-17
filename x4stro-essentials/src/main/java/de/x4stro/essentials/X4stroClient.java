package de.x4stro.essentials;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public class X4stroClient implements ClientModInitializer {
	public static final String MOD_ID = "x4stro_essentials";

	private static KeyBinding menuKey;
	private static KeyBinding invseeKey;

	@Override
	public void onInitializeClient() {
		Config.load();

		KeyBinding.Category category = KeyBinding.Category.create(Identifier.of(MOD_ID, "main"));

		menuKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key." + MOD_ID + ".menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
		invseeKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
			"key." + MOD_ID + ".invsee", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_V, category));

		ClientTickEvents.END_CLIENT_TICK.register(this::onTick);
	}

	private void onTick(MinecraftClient client) {
		if (client.player == null) return;

		while (menuKey.wasPressed()) {
			client.setScreen(new MenuScreen(null));
		}

		while (invseeKey.wasPressed()) {
			Config cfg = Config.get();
			if (!cfg.enabled || !cfg.invseeEnabled) continue;
			if (client.currentScreen != null) continue;

			if (client.crosshairTarget != null
				&& client.crosshairTarget.getType() == HitResult.Type.ENTITY
				&& ((EntityHitResult) client.crosshairTarget).getEntity() instanceof PlayerEntity target) {
				String name = target.getName().getString();
				client.player.networkHandler.sendChatCommand("invsee " + name);
			} else {
				client.player.sendMessage(Text.literal("§cKein Spieler im Fadenkreuz."), true);
			}
		}
	}
}
