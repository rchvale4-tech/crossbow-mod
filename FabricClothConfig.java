package com.yzhxe.autoreloadcrossbow;

import me.shedaniel.autoconfig.ConfigData;
import me.shedaniel.autoconfig.annotation.Config;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;

@Environment(EnvType.CLIENT)
@Config(name = AutoReloadCrossbowMod.MOD_ID)
public class FabricClothConfig implements ConfigData {
    public boolean enabledAutoReload = true;
    public boolean enabledAttackKeyShoot = true;
}
