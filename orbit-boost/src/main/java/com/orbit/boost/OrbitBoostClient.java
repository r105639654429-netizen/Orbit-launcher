package com.orbit.boost;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class OrbitBoostClient implements ClientModInitializer {
    public static int MAX_PARTICLES_PER_TICK = 180;
    @Override public void onInitializeClient() {
        Path config = FabricLoader.getInstance().getConfigDir().resolve("orbit-boost.properties");
        Properties p = new Properties();
        try {
            if (Files.exists(config)) try (var in = Files.newInputStream(config)) { p.load(in); }
            MAX_PARTICLES_PER_TICK = Math.max(0, Math.min(2000, Integer.parseInt(p.getProperty("maxParticlesPerTick", "180"))));
            p.setProperty("maxParticlesPerTick", Integer.toString(MAX_PARTICLES_PER_TICK));
            try (var out = Files.newOutputStream(config)) { p.store(out, "Orbit Boost client settings. Set 0 to block all particles; default 180 per tick."); }
        } catch (Exception e) {
            System.err.println("[Orbit Boost] Could not read config; using safe default: " + e.getMessage());
            MAX_PARTICLES_PER_TICK = 180;
        }
        System.out.println("[Orbit Boost] Active. Particle budget: " + MAX_PARTICLES_PER_TICK + " per tick.");
    }
}
