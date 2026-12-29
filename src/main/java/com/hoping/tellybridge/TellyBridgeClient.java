package com.hoping.tellybridge;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import net.minecraft.item.BlockItem;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import org.lwjgl.glfw.GLFW;

public final class TellyBridgeClient implements ClientModInitializer {
    private static KeyBinding toggleKey;
    private static boolean enabled;
    private static int placementCooldown;

    @Override
    public void onInitializeClient() {
        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.tellybridge.toggle",
                InputUtil.Type.KEYSYM,
                GLFW.GLFW_KEY_B,
                KeyBinding.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
                placementCooldown = 0;
            }

            if (client.player == null || client.world == null || client.interactionManager == null) {
                return;
            }

            if (!enabled || client.currentScreen != null) {
                return;
            }

            if (placementCooldown > 0) {
                placementCooldown--;
                return;
            }

            if (!(client.player.getMainHandStack().getItem() instanceof BlockItem)) {
                return;
            }

            if (!(client.crosshairTarget instanceof BlockHitResult hit)
                    || client.crosshairTarget.getType() != HitResult.Type.BLOCK) {
                return;
            }

            if (!client.world.getBlockState(hit.getBlockPos()).isSideSolidFullSquare(client.world, hit.getBlockPos(), hit.getSide())) {
                return;
            }

            var result = client.interactionManager.interactBlock(client.player, Hand.MAIN_HAND, hit);
            if (result.isAccepted()) {
                client.player.swingHand(Hand.MAIN_HAND);
                placementCooldown = 2;
            }
        });
    }
}
