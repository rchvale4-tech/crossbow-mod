package com.yzhxe.autoreloadcrossbow;

import com.yzhxe.autoreloadcrossbow.platform.Services;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.ConfigHolder;
import me.shedaniel.autoconfig.serializer.GsonConfigSerializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

import java.util.function.Consumer;

@Environment(EnvType.CLIENT)
public class FabricConfig {
    private static boolean enabledAutoReload = true;
    private static boolean enabledAttackKeyShoot = true;
    private static boolean clothConfigInstalled;

    public static void init() {
        clothConfigInstalled = Services.PLATFORM.isModLoaded("cloth-config");
        if (clothConfigInstalled) {
            ClothConfigCompat.init();
        }
    }

    public static void toggleEnabledAutoReload() {
        if (clothConfigInstalled) {
            ClothConfigCompat.modifyConfig(config ->
                    config.enabledAutoReload = !config.enabledAutoReload
            );
            return;
        }

        enabledAutoReload = !enabledAutoReload;
    }

    public static void toggleEnabledAttackKeyShoot() {
        if (clothConfigInstalled) {
            ClothConfigCompat.modifyConfig(config ->
                config.enabledAttackKeyShoot = !config.enabledAttackKeyShoot
            );
            return;
        }

        enabledAttackKeyShoot = !enabledAttackKeyShoot;
    }

    public static boolean isEnabledAutoReload() {
        return clothConfigInstalled
                ? ClothConfigCompat.getConfig().enabledAutoReload
                : enabledAutoReload;
    }

    public static boolean isEnabledAttackKeyShoot() {
        return clothConfigInstalled
                ? ClothConfigCompat.getConfig().enabledAttackKeyShoot
                : enabledAttackKeyShoot;
    }

    private static class ClothConfigCompat {
        private static void init() {
            AutoConfig.register(FabricClothConfig.class, GsonConfigSerializer::new);
        }

        private static FabricClothConfig getConfig() {
            return AutoConfig.getConfigHolder(FabricClothConfig.class).getConfig();
        }

        private static void modifyConfig(Consumer<FabricClothConfig> consumer) {
            ConfigHolder<FabricClothConfig> holder = AutoConfig.getConfigHolder(FabricClothConfig.class);
            consumer.accept(holder.getConfig());
            holder.save();
        }
    }
}
