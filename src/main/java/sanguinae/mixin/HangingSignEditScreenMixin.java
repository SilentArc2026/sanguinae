package sanguinae.mixin;

import net.minecraft.block.entity.SignBlockEntity;
import net.minecraft.client.gui.screen.ingame.AbstractSignEditScreen;
import net.minecraft.client.gui.screen.ingame.HangingSignEditScreen;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import sanguinae.Sanguinae;
import sanguinae.util.ModWoodTypes;

@Mixin(HangingSignEditScreen.class)
public abstract class HangingSignEditScreenMixin extends AbstractSignEditScreen {
    @Shadow
    @Final
    @Mutable
    private Identifier texture;

    protected HangingSignEditScreenMixin(SignBlockEntity blockEntity, boolean front, boolean filtered) {
        super(blockEntity, front, filtered);
    }

    @Inject(method = "<init>", at = @At("TAIL"))
    private void fixCustomHangingSignGuiTexture(SignBlockEntity blockEntity, boolean front, boolean filtered, CallbackInfo ci) {
        if (this.signType == ModWoodTypes.CHARRED) {

            String woodName = this.signType.name().contains(":")
                    ? this.signType.name().split(":")[1]
                    : this.signType.name();

            this.texture = Identifier.of(Sanguinae.MOD_ID, "textures/gui/hanging_signs/" + woodName + ".png");
        }
    }
}
