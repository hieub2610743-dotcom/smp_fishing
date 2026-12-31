package com.smp.fishing.service;

import com.smp.fishing.mixin.FishingBobberAccessor;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.entity.projectile.FishingBobberEntity;
import net.minecraft.server.network.ServerPlayerEntity;

import java.util.Map;
import java.util.WeakHashMap;

/** Rút ngắn thời gian chờ cá cắn theo mồi và cần. */
public final class BiteSpeed {
    private static final Map<FishingBobberEntity, Integer> LAST = new WeakHashMap<>();

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity player : server.getPlayerManager().getPlayerList()) {
                FishingBobberEntity bobber = player.fishHook;
                if (bobber == null) continue;
                FishingBobberAccessor acc = (FishingBobberAccessor) bobber;
                int now = acc.smpFishing$getWaitCountdown();
                // Giá trị tăng lên = vừa bắt đầu một lượt chờ mới
                if (now > LAST.getOrDefault(bobber, 0)) {
                    String biome = player.getWorld().getBiome(bobber.getBlockPos()).getKey()
                        .map(k -> k.getValue().toString()).orElse("");
                    double bonus = Gear.of(player, Gear.rodHand(player)).biteBonus(biome);
                    if (bonus > 0) {
                        now = Math.max(1, (int) Math.round(now / (1.0 + bonus)));
                        acc.smpFishing$setWaitCountdown(now);
                    }
                }
                LAST.put(bobber, now);
            }
        });
    }
}
