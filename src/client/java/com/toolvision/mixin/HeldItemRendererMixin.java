package com.toolvision.mixin;

import com.toolvision.ToolVisionConfig;
import net.minecraft.client.render.item.HeldItemRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {

    // Vanilla draws the bare arm here when your hand is empty (and for maps).
    @Inject(method = "renderArmHoldingItem", at = @At("HEAD"), cancellable = true, require = 0)
    private void toolvision$hideHand(CallbackInfo ci) {
        ToolVisionConfig c = ToolVisionConfig.get();
        if (c.enabled && c.hideHand) {
            ci.cancel();
        }
    }
}
