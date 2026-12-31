package com.smp.fishing.service;

import com.smp.fishing.item.BaitItem;
import com.smp.fishing.item.RodItem;
import com.smp.fishing.model.BaitType;
import com.smp.fishing.model.BossMechanic;
import com.smp.fishing.model.FishBehavior;
import com.smp.fishing.model.FishSpecies;
import com.smp.fishing.model.FishingSessionStart;
import com.smp.fishing.model.RodType;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.ItemStack;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.Hand;

/** Cần + mồi đang dùng và toàn bộ hiệu ứng của chúng (sheet CẦN CÂU và MỒI). */
public final class Gear {
    public final RodType rod;
    public final BaitType bait; // có thể null
    public final ItemStack baitStack;

    private Gear(RodType rod, ItemStack baitStack) {
        this.rod = rod;
        this.baitStack = baitStack;
        this.bait = baitStack.getItem() instanceof BaitItem b ? b.type : null;
    }

    public static Gear of(ServerPlayerEntity player, Hand rodHand) {
        ItemStack rodStack = player.getStackInHand(rodHand);
        ItemStack other = player.getStackInHand(rodHand == Hand.MAIN_HAND ? Hand.OFF_HAND : Hand.MAIN_HAND);
        RodType type = rodStack.getItem() instanceof RodItem r ? r.type : RodType.FISHING_ROD;
        return new Gear(type, other);
    }

    public static Hand rodHand(ServerPlayerEntity player) {
        return player.getMainHandStack().getItem() instanceof FishingRodItem ? Hand.MAIN_HAND : Hand.OFF_HAND;
    }

    /** Cộng thêm tốc độ cắn (0.35 = +35%). */
    public double biteBonus(String biomeId) {
        double v = bait == null ? 0.0 : bait.biteBonus;
        if (bait == BaitType.CORAL_BAIT && biomeId.contains("warm_ocean")) v += 0.50;
        if (rod == RodType.STAR_ROD && biomeId.contains("beach")) v += 0.10;
        return v;
    }

    public void applyRates(double[] pct, boolean thundering) {
        if (bait != null) {
            double[] target = {0, 0, bait.targetT2, bait.targetT3, bait.targetT4, 0};
            double fixed = 0, others = 0;
            for (int t = 1; t <= 5; t++) {
                if (target[t] > 0) fixed += target[t];
                else others += pct[t];
            }
            if (fixed > 0 && others > 0) {
                double scale = Math.max(0, 100 - fixed) / others;
                for (int t = 1; t <= 5; t++) pct[t] = target[t] > 0 ? target[t] : pct[t] * scale;
            }
        }
        if (rod == RodType.DIAMOND_ROD) boost(pct, 3, 1.15);
        if (rod == RodType.NETHERITE_ROD) boost(pct, 4, 1.20);
        if (rod == RodType.ELECTRIC_ROD && thundering) {
            boost(pct, 4, 1.35);
            boost(pct, 5, 1.35);
        }
        if (rod == RodType.ANCIENT_ROD || rod == RodType.ASTRAL_ROD) boost(pct, 5, 1.50);
        if (rod == RodType.GOLDEN_ROD) boost(pct, 5, 1.30);
        if (rod == RodType.ULTIMATE_ROD) boost(pct, 5, 1.75);
    }

    private static void boost(double[] pct, int tier, double mult) {
        double add = pct[tier] * (mult - 1.0);
        pct[tier] += add;
        pct[1] = Math.max(0.0, pct[1] - add);
    }

    public double speciesWeight(FishSpecies sp) {
        double w = sp.baseWeightInTier;
        if (bait == BaitType.CORAL_BAIT && sp.livesInWarmOcean()) w *= 1.5;
        if (rod == RodType.ICE_ROD && sp.livesInFrozen()) w *= 1.5;
        return w;
    }

    public double weightMult(FishSpecies sp, boolean raining) {
        if (rod == RodType.COPPER_ROD && raining) return 1.15;
        if (rod == RodType.CORAL_ROD && sp.livesInWarmOcean()) return 1.25;
        return 1.0;
    }

    public double priceBonus() {
        return rod == RodType.GOLDEN_ROD ? 0.20 : 0.0;
    }

    public void applyMinigame(FishingSessionStart s) {
        BossMechanic m = s.bossMechanic;
        float shrink = 1f, current = 1f, freeze = 1f, reverse = 1f, decoy = 1f, dark = 1f, view = 1f, drift = 1f;
        float samsara = 0.40f;
        switch (rod) {
            case IRON_ROD -> {
                if (s.behavior == FishBehavior.SINKER) s.fishSpeedMul = 0.85f;
                if (s.behavior == FishBehavior.DART) s.fishSpeedMul = 0.90f;
            }
            case DIAMOND_ROD -> { if (s.behavior == FishBehavior.BURST) s.fishSpeedMul = 0.80f; }
            case NETHERITE_ROD -> shrink *= 0.75f;
            case ICE_ROD -> freeze *= 0.50f;
            case ELECTRIC_ROD -> reverse *= 0.60f;
            case CORAL_ROD -> current *= 0.65f;
            case ANCIENT_ROD -> view = 2.0f;
            case GOLDEN_ROD -> decoy = 0.33f;
            case ASTRAL_ROD -> { drift *= 0.50f; samsara = 0.20f; }
            case ULTIMATE_ROD -> {
                shrink *= 0.5f; current *= 0.5f; freeze *= 0.5f; reverse *= 0.5f;
                decoy *= 0.5f; dark *= 0.5f; view = 2.0f; drift *= 0.5f; samsara = 0.20f;
            }
            default -> { }
        }
        if (bait != null) {
            switch (bait) {
                case THUNDER_BAIT -> reverse *= 0.65f;
                case FROST_BAIT -> freeze *= 0.60f;
                case COSMIC_BAIT -> drift *= 0.70f;
                case ABYSSAL_BAIT -> dark *= 0.65f;
                case GOLDEN_CORAL_BAIT -> decoy *= 0.70f;
                case CRIMSON_BAIT -> current *= 0.70f;
                case MOLLUSK_BAIT -> samsara = Math.min(samsara, 0.25f);
                default -> { }
            }
        }
        if (m == null) return;
        s.shrinkMul = shrink;
        s.currentMul = current;
        s.freezeMul = freeze;
        s.reverseMul = reverse;
        s.decoyMul = decoy;
        s.darkMul = dark;
        s.viewMul = view;
        s.driftMul = drift;
        s.samsaraPenalty = samsara;
    }
}
