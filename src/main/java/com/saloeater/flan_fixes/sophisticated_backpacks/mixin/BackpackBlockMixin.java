package com.saloeater.flan_fixes.sophisticated_backpacks.mixin;

import io.github.flemmli97.flan.api.ClaimHandler;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.p3pp3rf1y.sophisticatedbackpacks.backpack.BackpackBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static io.github.flemmli97.flan.api.permission.BuiltinPermission.INTERACTBLOCK;

@Mixin(value = BackpackBlock.class, remap = false)
public abstract class BackpackBlockMixin {
    @Inject(method = "hasPermissionsToPickup", at = @At("HEAD"), cancellable = true)
    private static void flan_fixes$hasPermissionsToPickup(Player player, BlockPos pos, CallbackInfoReturnable<Boolean> cir) {
        var canHit = ClaimHandler.canInteract((ServerPlayer) player, pos, INTERACTBLOCK);
        if (!canHit) {
            cir.setReturnValue(false);
        }
    }
}
