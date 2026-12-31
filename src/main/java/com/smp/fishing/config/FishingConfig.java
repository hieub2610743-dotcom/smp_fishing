package com.smp.fishing.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.smp.fishing.SmpFishingMod;
import com.smp.fishing.model.FishSpecies;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class FishingConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("smp_fishing_v2.json");

    // Spawn tier base weights (percent). theo sheet "TỈ LỆ BẬC"; combinedHighTierCapPercent là trần tùy chọn cho T4 + T5
    public double weightT1 = 45.0;
    public double weightT2 = 36.0;
    public double weightT3 = 16.0;
    public double weightT4 = 2.5;
    public double weightT5 = 0.5;
    public double combinedHighTierCapPercent = 100.0;

    // Gameplay rules
    public boolean luckAffectsHighTierCap = false;
    public boolean requireOpenWaterForBoss = false;
    public double legendaryQualityMaxPercent = 1.0;

    // v1.1.0 Hardcore minigame rules
    public boolean fakeBitesEnabled = true;
    public boolean loseFishOnStage1MissHighTier = true;

    // Profession restriction (synced with datapack smp_economy_jobs tag)
    public boolean requireFisherTag = true;
    public String fisherTag = "smp_fisher";

    // Broadcast settings
    public boolean broadcastT5Catch = true;
    public boolean broadcastLegendaryQuality = true;
    public boolean broadcastOnSnapHighTier = true;
    public int broadcastOnSnapMinTier = 4;

    // Anti-cheat duration floors (milliseconds)
    public int minSessionMsT1 = 2200;
    public int minSessionMsT2 = 2800;
    public int minSessionMsT3 = 4000;
    public int minSessionMsT4 = 4500;
    public int minSessionMsT5 = 5200;
    public int maxSessionMs = 120000;

    // Pass thresholds per tier (index 1..5)
    public int passT1 = 65, minStageT1 = 50;
    public int passT2 = 74, minStageT2 = 58;
    public int passT3 = 82, minStageT3 = 68;
    public int passT4 = 88, minStageT4 = 75;
    public int passT5 = 92, minStageT5 = 82;

    // Stage 2 Catch bar heights (0..1 fraction of column)
    public float barHeightT1 = 0.30f;
    public float barHeightT2 = 0.25f;
    public float barHeightT3 = 0.21f;
    public float barHeightT4 = 0.17f;
    public float barHeightT5 = 0.14f;

    // Charges per tier
    public int slackT1 = 4, brakeT1 = 2;
    public int slackT2 = 4, brakeT2 = 2;
    public int slackT3 = 3, brakeT3 = 2;
    public int slackT4 = 3, brakeT4 = 2;
    public int slackT5 = 2, brakeT5 = 1;

    // Time limits (seconds)
    public float maxTimeT1 = 35f;
    public float maxTimeT2 = 40f;
    public float maxTimeT3 = 45f;
    public float maxTimeT4 = 50f;
    public float maxTimeT5 = 55f;

    // v1.1.1 Editable reference prices (copper / đồng) for tooltip display, synced server -> client
    public LinkedHashMap<String, Long> pricesPerKg = defaultReferencePrices();

    private static FishingConfig INSTANCE;
    private static volatile Map<String, Long> syncedReferencePrices = null;

    public static LinkedHashMap<String, Long> defaultReferencePrices() {
        LinkedHashMap<String, Long> map = new LinkedHashMap<>();
        for (FishSpecies sp : FishSpecies.values()) {
            map.put(sp.id, sp.pricePerKg);
        }
        return map;
    }

    public static FishingConfig get() {
        if (INSTANCE == null) {
            load();
        }
        return INSTANCE;
    }

    /** Trả về false nếu file cấu hình bị lỗi (file được giữ nguyên để sửa). */
    public static boolean load() {
        if (Files.exists(CONFIG_PATH)) {
            try (Reader reader = Files.newBufferedReader(CONFIG_PATH, StandardCharsets.UTF_8)) {
                FishingConfig loaded = GSON.fromJson(reader, FishingConfig.class);
                if (loaded != null) {
                    boolean addedMissingPrices = loaded.ensureReferencePrices();
                    loaded.sanitize();
                    INSTANCE = loaded;
                    if (addedMissingPrices) {
                        save();
                    }
                    SmpFishingMod.LOGGER.info(
                        "Đã tải cấu hình smp_fishing_v2.json (T4={}%, T5={}%, cap gộp={}%, mồi giả={}, mất cá GĐ1 T4–T5={}, giá tham khảo={} loài).",
                        loaded.weightT4, loaded.weightT5, loaded.combinedHighTierCapPercent,
                        loaded.fakeBitesEnabled, loaded.loseFishOnStage1MissHighTier,
                        loaded.pricesPerKg.size()
                    );
                    return true;
                }
            } catch (Exception e) {
                SmpFishingMod.LOGGER.error("Không đọc được smp_fishing_v2.json — giữ nguyên file, chưa áp dụng thay đổi.", e);
                if (INSTANCE == null) {
                    INSTANCE = new FishingConfig();
                    INSTANCE.sanitize();
                }
                return false;
            }
        }
        INSTANCE = new FishingConfig();
        INSTANCE.sanitize();
        save();
        return true;
    }

    public static void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            try (Writer writer = Files.newBufferedWriter(CONFIG_PATH, StandardCharsets.UTF_8)) {
                GSON.toJson(INSTANCE, writer);
            }
        } catch (IOException e) {
            SmpFishingMod.LOGGER.error("Không lưu được smp_fishing_v2.json", e);
        }
    }

    private boolean ensureReferencePrices() {
        boolean changed = false;
        if (pricesPerKg == null) {
            pricesPerKg = defaultReferencePrices();
            return true;
        }
        LinkedHashMap<String, Long> normalized = new LinkedHashMap<>();
        for (FishSpecies sp : FishSpecies.values()) {
            Long raw = pricesPerKg.get(sp.id);
            if (raw == null) {
                normalized.put(sp.id, sp.pricePerKg);
                changed = true;
            } else {
                long clamped = Math.max(0L, raw);
                if (clamped != raw) {
                    changed = true;
                }
                normalized.put(sp.id, clamped);
            }
        }
        pricesPerKg = normalized;
        return changed;
    }

    public void sanitize() {
        weightT1 = Math.max(0.0, weightT1);
        weightT2 = Math.max(0.0, weightT2);
        weightT3 = Math.max(0.0, weightT3);
        weightT4 = Math.max(0.0, weightT4);
        weightT5 = Math.max(0.0, weightT5);
        combinedHighTierCapPercent = Math.max(0.0, Math.min(100.0, combinedHighTierCapPercent));
        legendaryQualityMaxPercent = Math.max(0.0, Math.min(5.0, legendaryQualityMaxPercent));
        broadcastOnSnapMinTier = Math.max(1, Math.min(5, broadcastOnSnapMinTier));
        maxSessionMs = Math.max(20000, Math.min(300000, maxSessionMs));
        if (weightT1 <= 0) weightT1 = 55.0;
        if (fisherTag == null || fisherTag.isBlank()) {
            fisherTag = "smp_fisher";
        } else {
            fisherTag = fisherTag.trim();
        }
        barHeightT1 = Math.max(0.10f, Math.min(0.45f, barHeightT1));
        barHeightT2 = Math.max(0.10f, Math.min(0.45f, barHeightT2));
        barHeightT3 = Math.max(0.10f, Math.min(0.45f, barHeightT3));
        barHeightT4 = Math.max(0.10f, Math.min(0.45f, barHeightT4));
        barHeightT5 = Math.max(0.10f, Math.min(0.45f, barHeightT5));
        ensureReferencePrices();
    }

    public long getReferencePrice(FishSpecies species) {
        if (species == null) {
            return 0L;
        }
        if (pricesPerKg != null) {
            Long value = pricesPerKg.get(species.id);
            if (value != null) {
                return Math.max(0L, value);
            }
        }
        return species.pricePerKg;
    }

    public static long getEffectiveReferencePrice(FishSpecies species) {
        if (species == null) {
            return 0L;
        }
        Map<String, Long> synced = syncedReferencePrices;
        if (synced != null) {
            Long value = synced.get(species.id);
            if (value != null) {
                return Math.max(0L, value);
            }
        }
        return get().getReferencePrice(species);
    }

    public static void applySyncedPrices(Map<String, Long> prices) {
        if (prices == null || prices.isEmpty()) {
            syncedReferencePrices = null;
            return;
        }
        LinkedHashMap<String, Long> copy = new LinkedHashMap<>();
        for (Map.Entry<String, Long> entry : prices.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                copy.put(entry.getKey(), Math.max(0L, entry.getValue()));
            }
        }
        syncedReferencePrices = Collections.unmodifiableMap(copy);
    }

    public static void clearSyncedPrices() {
        syncedReferencePrices = null;
    }

    public int getPassScore(int tier) {
        return switch (tier) {
            case 1 -> passT1;
            case 2 -> passT2;
            case 3 -> passT3;
            case 4 -> passT4;
            case 5 -> passT5;
            default -> passT1;
        };
    }

    public int getMinStageScore(int tier) {
        return switch (tier) {
            case 1 -> minStageT1;
            case 2 -> minStageT2;
            case 3 -> minStageT3;
            case 4 -> minStageT4;
            case 5 -> minStageT5;
            default -> minStageT1;
        };
    }

    public int getLandRounds(int tier) {
        return switch (tier) {
            case 3 -> 3;
            case 4 -> 4;
            case 5 -> 5;
            default -> 0;
        };
    }

    public float getBarHeight(int tier) {
        return switch (tier) {
            case 1 -> barHeightT1;
            case 2 -> barHeightT2;
            case 3 -> barHeightT3;
            case 4 -> barHeightT4;
            case 5 -> barHeightT5;
            default -> barHeightT1;
        };
    }

    public int getSlackCharges(int tier) {
        return switch (tier) {
            case 1 -> slackT1;
            case 2 -> slackT2;
            case 3 -> slackT3;
            case 4 -> slackT4;
            case 5 -> slackT5;
            default -> slackT1;
        };
    }

    public int getBrakeCharges(int tier) {
        return switch (tier) {
            case 1 -> brakeT1;
            case 2 -> brakeT2;
            case 3 -> brakeT3;
            case 4 -> brakeT4;
            case 5 -> brakeT5;
            default -> brakeT1;
        };
    }

    public float getMaxTimeSec(int tier) {
        return switch (tier) {
            case 1 -> maxTimeT1;
            case 2 -> maxTimeT2;
            case 3 -> maxTimeT3;
            case 4 -> maxTimeT4;
            case 5 -> maxTimeT5;
            default -> maxTimeT1;
        };
    }

    public int getMinSessionMs(int tier) {
        return switch (tier) {
            case 1 -> minSessionMsT1;
            case 2 -> minSessionMsT2;
            case 3 -> minSessionMsT3;
            case 4 -> minSessionMsT4;
            case 5 -> minSessionMsT5;
            default -> minSessionMsT1;
        };
    }
}
