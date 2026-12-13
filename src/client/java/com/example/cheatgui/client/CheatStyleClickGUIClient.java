package com.example.cheatgui.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;
import org.lwjgl.glfw.GLFW;

public class CheatStyleClickGUIClient implements ClientModInitializer {
	public static KeyMapping openGuiKey;

	@Override
	public void onInitializeClient() {
		KeyMapping.Category category = KeyMapping.Category.register(
			Identifier.fromNamespaceAndPath("cheat-style-click-gui", "main")
		);

		openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
			"key.cheat-style-click-gui.open_gui",
			InputConstants.Type.KEYSYM,
			GLFW.GLFW_KEY_RIGHT_SHIFT, // na telefonie / w launcherze wygodniej często przypisać np. prawy Shift lub inny klawisz niż prawy Alt
			category
		));

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (openGuiKey.consumeClick()) {
				if (client.player != null && client.screen == null) {
					// Tutaj podepniesz otwieranie swojego ekranu GUI, np.:
					// client.setScreen(new ClickGuiScreen());
				}
			}
		});
	}
}
