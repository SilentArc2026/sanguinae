package sanguinae.mixin;

import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sanguinae.util.BracerHolder;

@Mixin(ServerPlayerEntity.class)
public abstract class ServerPlayerEntityMixin {
    @Inject(method = "copyFrom", at = @At("TAIL"))
    private void copyBracerOnRespawn(ServerPlayerEntity oldPlayer, boolean alive, CallbackInfo ci) {
        ItemStack oldBracer = ((BracerHolder) oldPlayer).sanguinae$getBracerInventory().getStack(0);
        ((BracerHolder) this).sanguinae$getBracerInventory().setStack(0, oldBracer.copy());
    }
}
