package de.elytraguard.mixin;

import de.elytraguard.GuardConfig;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public abstract class PlayerEntityMixin {
    @Inject(method = "dropItem(Lnet/minecraft/item/ItemStack;Z)Lnet/minecraft/entity/ItemEntity;",
            at = @At("HEAD"), cancellable = true)
    private void elytraguard$blockElytraDrop(ItemStack stack, boolean retainOwnership,
                                             CallbackInfoReturnable<ItemEntity> cir) {
        if (GuardConfig.enabled && GuardConfig.blockDropping && stack.isOf(Items.ELYTRA)) {
            cir.setReturnValue(null);
        }
    }

    @Inject(method = "dropCreativeStack(Lnet/minecraft/item/ItemStack;)V",
            at = @At("HEAD"), cancellable = true)
    private void elytraguard$blockCreativeElytraDrop(ItemStack stack, CallbackInfo ci) {
        if (GuardConfig.enabled && GuardConfig.blockDropping && stack.isOf(Items.ELYTRA)) {
            ci.cancel();
        }
    }
}
