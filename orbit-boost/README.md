# Orbit Boost

Client-side Fabric performance helper for Minecraft Java 1.21.11.

Build with Java 21 and Gradle: `gradle clean build`. The remapped mod jar is produced in `build/libs/`.

The first optimization limits particle creation per game tick. Configure `maxParticlesPerTick` in `config/orbit-boost.properties` (default 180; set 0 to suppress all particles).
