package com.yzhxe.autoreloadcrossbow.mixin;

import com.yzhxe.autoreloadcrossbow.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Inject(method = "startAttack()Z", at = @At("HEAD"), cancellable = true)
    private void shootCrossbowByAttack(CallbackInfoReturnable<Boolean> cir) {
        if (!Services.PLATFORM.canUseAttackKeyToShootCrossbow()) return;

        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.player == null || minecraft.player.isHandsBusy()) return;

        ItemStack heldItem = minecraft.player.getMainHandItem();
        if (heldItem.is(Items.CROSSBOW) && CrossbowItem.isCharged(heldItem)) {
            Services.PLATFORM.incrementClickTick(minecraft.options.keyUse);
            cir.setReturnValue(true);
        }
    }
}
