package com.orbit.boost.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import com.orbit.boost.EntityRenderLimiter;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderDispatcher.class)
public abstract class EntityRenderLimitMixin {
    @Inject(method = "submit", at = @At("HEAD"), cancellable = true)
    private void orbitBoost$limitEntitiesPerBlock(
            EntityRenderState renderState,
            CameraRenderState camera,
            double x, double y, double z,
            PoseStack poseStack,
            SubmitNodeCollector submitNodeCollector,
            CallbackInfo ci) {
        if (!EntityRenderLimiter.allow(renderState)) {
            ci.cancel();
        }
    }
}
