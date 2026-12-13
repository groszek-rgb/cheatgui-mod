package com.example.cheatgui.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.ChatScreen;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class CheatStyleClickGUIClient implements ClientModInitializer {
	public static KeyMapping openGuiKey;

	@Override
	public void onInitializeClient() {
		KeyMapping.Category category = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath("cheat-style-click-gui", "main")
		);

		openGuiKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
			"key.cheat-style-click-gui.open_gui",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_RIGHT_SHIFT,
			category
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openGuiKey.consumeClick()) {
				if (client.player != null && client.screen == null) {
					// Tymczasowy test otwierania ekranu po wciśnięciu klawisza:
					client.setScreen(new ChatScreen("", false));
				}
			}
		});
	}
}
