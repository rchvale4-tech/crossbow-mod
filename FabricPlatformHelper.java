package com.yzhxe.autoreloadcrossbow.platform;

import com.yzhxe.autoreloadcrossbow.FabricConfig;
import com.yzhxe.autoreloadcrossbow.platform.services.IPlatformHelper;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.KeyMapping;

@Environment(EnvType.CLIENT)
public class FabricPlatformHelper implements IPlatformHelper {
    @Override
    public String getPlatformName() {
        return "Fabric";
    }

    @Override
    public boolean isModLoaded(String modId) {
        return FabricLoader.getInstance().isModLoaded(modId);
    }

    @Override
    public boolean isDevelopmentEnvironment() {
        return FabricLoader.getInstance().isDevelopmentEnvironment();
    }

    @Override
    public boolean isAutoReloadEnabled() {
        return FabricConfig.isEnabledAutoReload();
    }

    @Override
    public boolean canUseAttackKeyToShootCrossbow() {
        return FabricConfig.isEnabledAttackKeyShoot();
    }

    @Override
    public void toggleAutoReloadEnabled() {
        FabricConfig.toggleEnabledAutoReload();
        IPlatformHelper.super.toggleAutoReloadEnabled();
    }

    @Override
    public void toggleAttackKeyShoot() {
        FabricConfig.toggleEnabledAttackKeyShoot();
        IPlatformHelper.super.toggleAttackKeyShoot();
    }

    @Override
    public void incrementClickTick(KeyMapping key) {
        key.clickCount++;
    }
}
