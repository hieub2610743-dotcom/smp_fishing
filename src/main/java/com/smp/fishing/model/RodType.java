package com.smp.fishing.model;

public enum RodType {

    FISHING_ROD("fishing_rod", "Cần câu", 1, 3.0, 45, "Không có"),
    STAR_ROD("star_rod", "Cần câu sao biển", 2, 5.0, 60, "Tăng 10% tốc độ cắn tại Beach"),
    COPPER_ROD("copper_rod", "Cần câu đồng", 2, 8.0, 90, "Tăng 15% trọng số cá khi Mưa/Sấm sét"),
    IRON_ROD("iron_rod", "Cần câu sắt", 2, 15.0, 140, "Ổn định trước sinker, giảm 10% độ giật của dart"),
    DIAMOND_ROD("diamond_rod", "Cần câu kim cương", 3, 125.0, 280, "Giảm 20% lực bứt tốc burst; Tăng 15% tỉ lệ bắt cá T3"),
    NETHERITE_ROD("netherite_rod", "Cần câu netherite", 3, 350.0, 450, "Bền nhiệt, giảm 25% phạt shrink_bar; Tăng 20% tỉ lệ bắt cá T4"),
    ICE_ROD("ice_rod", "Cần câu băng giá", 4, 400.0, 500, "Tăng 50% tỉ lệ bắt cá vùng Frozen; giảm 50% thời lượng freeze_bar"),
    ELECTRIC_ROD("electric_rod", "Cần câu điện", 4, 500.0, 480, "Tăng 35% tỉ lệ bắt cá khi có sấm sét; Giảm 40% reverse_controls"),
    CORAL_ROD("coral_rod", "Cần câu san hô lửa", 4, 400.0, 480, "Tăng 25% trọng số cá Warm Ocean; Giảm 35% lực dòng đẩy shrink_bar"),
    ANCIENT_ROD("ancient_rod", "Cần câu cổ đại", 5, 1500.0, 1000, "Mở rộng vùng nhìn abyssal_darkness; Tăng 50% tỉ lệ bắt cá T5"),
    GOLDEN_ROD("golden_rod", "Cần câu hoàng kim", 5, 1200.0, 1000, "Tăng 20% Giá bán cá; Làm mờ 2/3 bản sao decoy_clones; Tăng 30% tỉ lệ bắt cá T5"),
    ASTRAL_ROD("astral_rod", "Cần câu tinh hà", 5, 1500.0, 1200, "Tăng 50% tỉ lệ bắt cá T5; giảm tốc đẩy của astral_drift; giảm phạt samsara_cycle xuống 20%"),
    ULTIMATE_ROD("ultimate_rod", "Cần câu tối thượng", 6, 2000.0, 10000, "Tăng 75% tỉ lệ bắt cá T5; giảm tác dụng của tất cả hiệu ứng bất lợi của cá T5");

    public final String id;
    public final String viName;
    public final int tier;
    public final double loadKg;
    public final int durability;
    public final String effect;

    RodType(String id, String viName, int tier, double loadKg, int durability, String effect) {
        this.id = id;
        this.viName = viName;
        this.tier = tier;
        this.loadKg = loadKg;
        this.durability = durability;
        this.effect = effect;
    }
}
