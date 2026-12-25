package com.yzhxe.autoreloadcrossbow;

import com.mojang.blaze3d.platform.InputConstants;
import com.yzhxe.autoreloadcrossbow.platform.Services;
import me.shedaniel.autoconfig.AutoConfigClient;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.ChatFormatting;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;


@Environment(EnvType.CLIENT)
public class FabricAutoReloadCrossbowMod implements ClientModInitializer {
    public static final KeyMapping.Category KEY_CATEGORY = new KeyMapping.Category(AutoReloadCrossbowMod.id("category"));
    public static final KeyMapping KEY_TOGGLE_AUTO_RELOAD = new KeyMapping(
            "key.autoreloadcrossbow.toggle_auto_reload",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_B,
            KEY_CATEGORY
    );
    public static final KeyMapping KEY_TOGGLE_ATTACK_KEY_SHOOT = new KeyMapping(
            "key.autoreloadcrossbow.toggle_attack_key_shoot",
            InputConstants.Type.KEYBOARD,
            InputConstants.KEY_N,
            KEY_CATEGORY
    );

    @Override
    public void onInitializeClient() {
        AutoReloadCrossbowMod.init();
        FabricConfig.init();
        KeyMappingHelper.registerKeyMapping(KEY_TOGGLE_AUTO_RELOAD);
        KeyMappingHelper.registerKeyMapping(KEY_TOGGLE_ATTACK_KEY_SHOOT);

        ClientTickEvents.END_LEVEL_TICK.register((_) -> {
            while (KEY_TOGGLE_AUTO_RELOAD.consumeClick()) {
                Services.PLATFORM.toggleAutoReloadEnabled();
            }

            while (KEY_TOGGLE_ATTACK_KEY_SHOOT.consumeClick()) {
                Services.PLATFORM.toggleAttackKeyShoot();
            }

            AutoReloadCrossbowMod.clientPostTick();
        });
    }
}
