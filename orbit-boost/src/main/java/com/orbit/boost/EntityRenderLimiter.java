package com.orbit.boost;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.core.BlockPos;

import java.util.HashMap;
import java.util.Map;

public final class EntityRenderLimiter {
    private static final Map<Long, Integer> RENDERED_PER_BLOCK = new HashMap<>();

    private EntityRenderLimiter() {}

    public static void beginFrame() {
        RENDERED_PER_BLOCK.clear();
    }

    public static boolean allow(EntityRenderState state) {
        // Never hide player avatars.
        if (state instanceof AvatarRenderState) return true;

        int limit = OrbitBoostClient.MAX_ENTITIES_PER_BLOCK;
        if (limit <= 0) return true;

        long blockKey = BlockPos.containing(state.x, state.y, state.z).asLong();
        int rendered = RENDERED_PER_BLOCK.getOrDefault(blockKey, 0);
        if (rendered >= limit) return false;

        RENDERED_PER_BLOCK.put(blockKey, rendered + 1);
        return true;
    }
}
