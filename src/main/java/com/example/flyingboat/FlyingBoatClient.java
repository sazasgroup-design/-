package com.example.flyingboat;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public class FlyingBoatClient implements ClientModInitializer {
    public static boolean flyEnabled = true;
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
        Identifier.fromNamespaceAndPath("flyingboat", "main")
    );
    private static KeyMapping toggleKey;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyMappingHelper.registerKeyMapping(new KeyMapping(
            "key.flyingboat.toggle",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_Z,
            CATEGORY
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
