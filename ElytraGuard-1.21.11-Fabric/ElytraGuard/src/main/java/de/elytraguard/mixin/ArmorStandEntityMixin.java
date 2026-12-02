package de.elytraguard.mixin;

import de.elytraguard.GuardConfig;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.decoration.ArmorStandEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ArmorStandEntity.class)
public abstract class ArmorStandEntityMixin {
    @Inject(method = "equip(Lnet/minecraft/entity/player/PlayerEntity;Lnet/minecraft/entity/EquipmentSlot;Lnet/minecraft/item/ItemStack;Lnet/minecraft/util/Hand;)Z",
            at = @At("HEAD"), cancellable = true)
    private void elytraguard$blockElytraPlacement(PlayerEntity player, EquipmentSlot slot,
                                                   ItemStack stack, Hand hand,
                                                   CallbackInfoReturnable<Boolean> cir) {
        if (GuardConfig.enabled && GuardConfig.blockArmorStand && stack.isOf(Items.ELYTRA)) {
            cir.setReturnValue(false);
        }
    }
}
