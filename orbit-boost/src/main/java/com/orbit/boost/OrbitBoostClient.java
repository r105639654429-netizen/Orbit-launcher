package com.orbit.boost;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class OrbitBoostClient implements ClientModInitializer {
    public static int MAX_PARTICLES_PER_TICK = 180;
    public static int MAX_ENTITIES_PER_BLOCK = 2;

    @Override public void onInitializeClient() {
        Path config = FabricLoader.getInstance().getConfigDir().resolve("orbit-boost.properties");
        Properties p = new Properties();
        try {
            if (Files.exists(config)) try (var in = Files.newInputStream(config)) { p.load(in); }
            MAX_PARTICLES_PER_TICK = Math.max(0, Math.min(2000, Integer.parseInt(p.getProperty("maxParticlesPerTick", "180"))));
            MAX_ENTITIES_PER_BLOCK = Math.max(1, Math.min(16, Integer.parseInt(p.getProperty("maxEntitiesPerBlock", "2"))));
            p.setProperty("maxParticlesPerTick", Integer.toString(MAX_PARTICLES_PER_TICK));
            p.setProperty("maxEntitiesPerBlock", Integer.toString(MAX_ENTITIES_PER_BLOCK));
            try (var out = Files.newOutputStream(config)) { p.store(out, "Orbit Boost client settings. Particle limit: 0-2000 per tick. Entity render limit: 1-16 per block."); }
        } catch (Exception e) {
            System.err.println("[Orbit Boost] Could not read config; using safe defaults: " + e.getMessage());
            MAX_PARTICLES_PER_TICK = 180;
            MAX_ENTITIES_PER_BLOCK = 2;
        }
        System.out.println("[Orbit Boost] Active. Particle budget: " + MAX_PARTICLES_PER_TICK
                + " per tick; entity render budget: " + MAX_ENTITIES_PER_BLOCK + " per block.");
    }
}
