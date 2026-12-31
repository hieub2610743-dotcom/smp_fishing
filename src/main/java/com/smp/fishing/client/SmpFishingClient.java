package com.smp.fishing.client;

import com.smp.fishing.config.FishingConfig;
import com.smp.fishing.model.FishingResult;
import com.smp.fishing.model.FishingSessionStart;
import com.smp.fishing.network.FishingPackets;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

import java.util.Map;

@Environment(EnvType.CLIENT)
public class SmpFishingClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(FishingPackets.START_SESSION, (client, handler, buf, responseSender) -> {
            FishingSessionStart start = FishingPackets.readStartSession(buf);
            client.execute(() -> client.setScreen(new FishingMinigameScreen(start)));
        });

        ClientPlayNetworking.registerGlobalReceiver(FishingPackets.SHOW_RESULT, (client, handler, buf, responseSender) -> {
            FishingResult res = FishingPackets.readShowResult(buf);
            client.execute(() -> {
                if (client.currentScreen instanceof FishingMinigameScreen screen) {
                    screen.showServerResult(res);
                }
            });
        });

        ClientPlayNetworking.registerGlobalReceiver(FishingPackets.SYNC_PRICES, (client, handler, buf, responseSender) -> {
            Map<String, Long> prices = FishingPackets.readSyncPrices(buf);
            client.execute(() -> FishingConfig.applySyncedPrices(prices));
        });

        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) ->
            FishingConfig.clearSyncedPrices()
        );
    }
}
