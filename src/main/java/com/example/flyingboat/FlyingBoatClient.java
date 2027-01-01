package com.example.flyingboat;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import org.lwjgl.glfw.GLFW;

public class FlyingBoatClient implements ClientModInitializer {
    public static boolean flyEnabled = true;
    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.flyingboat.toggle",
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_Z,
            "category.flyingboat"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.consumeClick()) {
                flyEnabled = !flyEnabled;
                if (client.player != null) {
                    client.player.displayClientMessage(
                        Component.literal(flyEnabled ? "Полёт на лодке: ВКЛ" : "Полёт на лодке: ВЫКЛ"),
                        true
                    );
                }
            }
        });
    }
}
