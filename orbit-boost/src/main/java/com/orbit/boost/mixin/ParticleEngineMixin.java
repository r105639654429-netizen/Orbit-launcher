package com.orbit.boost.mixin;

import com.orbit.boost.OrbitBoostClient;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.particles.ParticleOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientLevel.class)
public abstract class ParticleEngineMixin {
    private long orbitBoost$lastTick = Long.MIN_VALUE;
    private int orbitBoost$particlesThisTick = 0;

    @Inject(method = "addParticle", at = @At("HEAD"), cancellable = true)
    private void orbitBoost$limitParticleLoad(
            ParticleOptions particleOptions,
            boolean force,
            boolean canSpawnOnMinimal,
            double x, double y, double z,
            double velocityX, double velocityY, double velocityZ,
            CallbackInfo ci) {
        if (force) return;

        long tick = ((ClientLevel) (Object) this).getGameTime();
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
