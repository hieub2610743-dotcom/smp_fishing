package com.smp.fishing.model;

public enum BaitType {

    WORM_BAIT("worm_bait", "Giun", 1, "Tăng 35% tốc độ cắn", 0.35, 0.0, 0.0, 0.0, 0, null),
    LURE_BAIT("lure_bait", "Mồi Giả", 2, "Tăng 20% tốc độ cắn; Có 50% không bị tiêu hao", 0.2, 0.0, 0.0, 0.0, 0, null),
    SHRIMP_BAIT("shrimp_bait", "Mồi Tôm", 2, "Tăng tỉ lệ bắt được cá T2 từ 36%->44%, T3 từ 16%->18%; +20% tốc độ cắn", 0.2, 44.0, 18.0, 0.0, 0, null),
    FISH_BAIT("fish_bait", "Mồi Cá", 2, "Tăng tỉ lệ bắt cá T2 lên 42%, T3 lên 24%, +25% tốc độ cắn", 0.25, 42.0, 24.0, 0.0, 0, null),
    OCTOPUS_BAIT("octopus_bait", "Mồi Bạch Tuộc", 3, "Tăng tỉ lệ T3 lên 30%; T4 lên 4,5%; Tăng 35% tốc độ cắn", 0.35, 0.0, 30.0, 4.5, 0, null),
    GLOW_BAIT("glow_bait", "Mồi Phát Quang", 3, "Tăng 50% tốc độ cắn; Tăng tỉ lệ bắt T3 lên 30%; T4 lên 3%", 0.5, 0.0, 30.0, 3.0, 0, null),
    CORAL_BAIT("coral_bait", "Mồi San Hô", 4, "Tăng tốc độ bắt cá ở Warm Ocean lên thêm 50%; tăng tỉ lệ của các loài đặc biệt ở Warm Ocean lên 50%", 0, 0.0, 0.0, 0.0, 0, null),
    THUNDER_BAIT("thunder_bait", "Mồi Sấm Sét", 5, "Tăng tỉ lệ gặp Boss Sấm Rền Thủy Quái lên 30%, giảm 35% reverse_controls, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "thunderbolt_leviathan"),
    FROST_BAIT("frost_bait", "Mồi Băng Giá", 5, "Tăng tỉ lệ gặp Boss Kỳ Lân Băng Giá lên 30%, giảm 40% freeze_bar, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "glacial_narwhal"),
    COSMIC_BAIT("cosmic_bait", "Mồi Vũ Trụ", 5, "Tăng tỉ lệ gặp Boss Cá Đuối Thiên Hà lên 30%, giảm 30% astral_drift, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "astral_manta_ray"),
    ABYSSAL_BAIT("abyssal_bait", "Mồi Vực Thẩm", 5, "Tăng tỉ lệ gặp Boss Cổ Ngư Vực Thẩm lên 30%, giảm 35% độ tối của abyssal_darkness, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "abyssal_ancient_fish"),
    GOLDEN_CORAL_BAIT("golden_coral_bait", "Mồi San Hô Hoàng Kim", 5, "Tăng tỉ lệ gặp Boss San Hô Hoàng Kim lên 30%, làm cho các bản sao của decoy_clones mờ đi 30%, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "golden_coral_king"),
    CRIMSON_BAIT("crimson_bait", "Mồi Xích Huyết", 5, "Tăng tỉ lệ gặp Boss Long Ngư Xích Huyết lên 30%, làm giảm lực đẩy của shrink_bar đi 30%, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "crimson_dragonfish"),
    MOLLUSK_BAIT("mollusk_bait", "Mồi Thân Mềm", 5, "Tăng tỉ lệ gặp Boss Thủy Mẫu Luân Hồi lên 30%, giảm phạt của samsara_cycle xuống 25%, pity 30", 0, 0.0, 0.0, 0.0, 0.3, "immortal_jellyfish"),
    OMNI_BAIT("omni_bait", "Mồi Vạn Vương", 6, "Tăng tỉ lệ gặp Boss bất kì lên 60%, bỏ qua toàn bộ điều kiện", 0, 0.0, 0.0, 0.0, 0.6, null);

    public final String id;
    public final String viName;
    public final int tier;
    public final String effect;
    public final double biteBonus;
    public final double targetT2;
    public final double targetT3;
    public final double targetT4;
    public final double bossChance;
    public final String bossId;

    BaitType(String id, String viName, int tier, String effect, double biteBonus, double targetT2, double targetT3, double targetT4, double bossChance, String bossId) {
        this.id = id;
        this.viName = viName;
        this.tier = tier;
        this.effect = effect;
        this.biteBonus = biteBonus;
        this.targetT2 = targetT2;
        this.targetT3 = targetT3;
        this.targetT4 = targetT4;
        this.bossChance = bossChance;
        this.bossId = bossId;
    }
}
