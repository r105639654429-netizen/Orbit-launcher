package com.orbit.boost.mixin;

import com.orbit.boost.OrbitBoostClient;
import net.minecraft.client.Minecraft;
import net.minecraft.client.particle.Particle;
import net.minecraft.client.particle.ParticleEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ParticleEngine.class)
public abstract class ParticleEngineMixin {
    @Shadow private Minecraft minecraft;
    private long orbitBoost$lastTick = Long.MIN_VALUE;
    private int orbitBoost$particlesThisTick = 0;

    @Inject(method = "add", at = @At("HEAD"), cancellable = true)
    private void orbitBoost$limitParticleLoad(Particle particle, CallbackInfo ci) {
        if (minecraft == null || minecraft.level == null) return;
        long tick = minecraft.level.getGameTime();
        if (tick != orbitBoost$lastTick) {
            orbitBoost$lastTick = tick;
            orbitBoost$particlesThisTick = 0;
        }
        if (orbitBoost$particlesThisTick >= OrbitBoostClient.MAX_PARTICLES_PER_TICK) {
            ci.cancel();
            return;
        }
        orbitBoost$particlesThisTick++;
    }
}
