package com.smp.fishing.model;

import java.util.Locale;

/** Sinh từ sheet "CÁC LOÀI CÁ" trong FISHING.xlsx. */
public enum FishSpecies {
    TIGER_SHRIMP("tiger_shrimp", "Tôm Sú", 1, false, FishBehavior.DART, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 1.0, 28, 35, 1L, "Nấu lên ăn khá ngon"),
    TILAPIA("tilapia", "Cá Rô Phi", 1, false, FishBehavior.FLOATER, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 2.0, 28, 44, 1L, "Nấu lên ăn tàm tạm"),
    MACKEREL("mackerel", "Cá Thu", 1, false, FishBehavior.DART, BossMechanic.NONE,
        "Toàn bộ Biome Ocean · Cả ngày · Mọi thời tiết", "OCEAN", Time.ANY, Weather.ANY, 0.5, 2.0, 28, 44, 2L, "Ăn nhiều là ngộ độc thủy ngân đó ku"),
    SQUID("squid", "Mực Ống", 1, false, FishBehavior.FLOATER, BossMechanic.NONE,
        "Toàn bộ Biome Ocean · Cả ngày · Mọi thời tiết", "OCEAN", Time.ANY, Weather.ANY, 0.5, 2.0, 28, 44, 2L, "Nấu lẩu ăn khá ngon"),
    STARFISH("starfish", "Sao Biển", 1, false, FishBehavior.FLOATER, BossMechanic.NONE,
        "Toàn bộ Biome Beach · Cả ngày · Mọi thời tiết", "BEACH", Time.ANY, Weather.ANY, 0.5, 1.0, 28, 35, 1L, "Ăn đéo ngon"),
    GRASS_CARP("grass_carp", "Cá Trắm Cỏ", 1, false, FishBehavior.MIXED, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 1.5, 3.0, 40, 50, 1L, "Ăn đéo ngon, được cái to"),
    CLOWN_FISH("clown_fish", "Cá Hề", 1, false, FishBehavior.MIXED, BossMechanic.NONE,
        "Toàn bộ Biome Ocean · Cả ngày · Mọi thời tiết", "OCEAN", Time.ANY, Weather.ANY, 0.5, 1.5, 28, 40, 1L, "Nấu lên ăn tàm tạm"),
    BONYLIP_BARB("bonylip_barb", "Cá Linh", 1, false, FishBehavior.MIXED, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 2.0, 28, 44, 1L, "Nấu lên ăn khá ngon"),
    RICE_FIELD_CRAB("rice_field_crab", "Cua Đồng", 1, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 2.0, 28, 44, 3L, "Nấu lên ăn khá ngon"),
    SALMON("salmon", "Cá Hồi", 1, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Toàn bộ Biome Ocean · Cả ngày · Mọi thời tiết", "OCEAN", Time.ANY, Weather.ANY, 0.5, 3.0, 28, 50, 3L, "Có thể làm sushi để ăn"),
    BLUEFIN_TUNA("bluefin_tuna", "Cá Ngừ Vây Xanh", 2, false, FishBehavior.MIXED, BossMechanic.NONE,
        "Deep Ocean · Cả ngày · Mọi thời tiết", "DEEP_OCEAN", Time.ANY, Weather.ANY, 4.0, 6.0, 56, 64, 3L, "Có thể làm sushi để ăn"),
    STRIPED_SNAKEHEAD("striped_snakehead", "Cá Lóc", 2, false, FishBehavior.MIXED, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 2.0, 3.0, 44, 50, 2L, "Nấu lên ăn khá ngon"),
    OYSTER("oyster", "Hàu", 2, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 10.0, 28, 75, 2L, "Nấu lên ăn khá ngon"),
    EEL("eel", "Lươn", 2, false, FishBehavior.DART, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 3.0, 28, 50, 2L, "Nấu lên ăn khá ngon"),
    CATFISH("catfish", "Cá Trê", 2, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 4.0, 28, 56, 2L, "Nấu lên ăn khá ngon"),
    OCTOPUS("octopus", "Bạch Tuộc", 2, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Deep Ocean · Cả ngày · Mọi thời tiết", "DEEP_OCEAN", Time.ANY, Weather.ANY, 0.5, 3.0, 28, 50, 3L, "Nấu lên ăn khá ngon; Có thể làm sashimi"),
    KING_CRAB("king_crab", "Cua Hoàng Đế", 2, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Deep Ocean · Cả ngày · Mọi thời tiết", "DEEP_OCEAN", Time.ANY, Weather.ANY, 4.0, 6.0, 56, 64, 4L, "Nấu lên ăn khá ngon"),
    GIANT_PRAWN("giant_prawn", "Tôm Càng Xanh", 2, false, FishBehavior.BURST, BossMechanic.NONE,
        "River, Ocean · Cả ngày · Mọi thời tiết", "RIVER|OCEAN", Time.ANY, Weather.ANY, 0.5, 2.0, 28, 44, 3L, "Nấu lên ăn khá ngon"),
    LOBSTER("lobster", "Tôm Hùm", 2, false, FishBehavior.BURST, BossMechanic.NONE,
        "Ocean · Cả ngày · Mọi thời tiết", "OCEAN", Time.ANY, Weather.ANY, 0.5, 6.0, 28, 64, 4L, "Nấu lên ăn khá ngon"),
    SWORD_FISH("sword_fish", "Cá Kiếm", 3, false, FishBehavior.BURST, BossMechanic.NONE,
        "Ocean · Hoàng hôn · Mọi thời tiết", "OCEAN", Time.DUSK, Weather.ANY, 7.0, 10.0, 67, 75, 13L, "Thông qua một vài quá trình xử lí có thể trở thành VŨ KHÍ"),
    SEA_TURTLE("sea_turtle", "Rùa Biển", 3, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Ocean; Beach · Đêm · Mọi thời tiết", "OCEAN|BEACH", Time.NIGHT, Weather.ANY, 9.0, 15.0, 73, 86, 12L, "Thông qua một vài quá trình xử lí có thể trở thành ÁO GIÁP"),
    PIRANHA("piranha", "Piranha", 3, false, FishBehavior.BURST, BossMechanic.NONE,
        "River, Swamp · Đêm · Mọi thời tiết", "RIVER|SWAMP", Time.NIGHT, Weather.ANY, 0.5, 1.0, 28, 35, 30L, "Nấu lên ăn khá ngon"),
    NAUTILUS("nautilus", "Ốc Anh Vũ", 3, false, FishBehavior.BURST, BossMechanic.NONE,
        "Deep Ocean · Đêm · Mọi thời tiết", "DEEP_OCEAN", Time.NIGHT, Weather.ANY, 1.5, 3.0, 40, 50, 10L, "Thông qua một vài quá trình xử lí có thể trở thành MŨ GIÁP"),
    GIANT_ISOPOD("giant_isopod", "Bọ Khổng Lồ", 3, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Ocean · Cả ngày · Mọi thời tiết", "OCEAN", Time.ANY, Weather.ANY, 1.5, 2.0, 40, 44, 12L, "Nấu lên ăn khá ngon"),
    GIANT_SQUID("giant_squid", "Mực Khổng Lồ", 3, false, FishBehavior.DART, BossMechanic.NONE,
        "Deep Ocean · Đêm · Mưa", "DEEP_OCEAN", Time.NIGHT, Weather.RAIN, 85.0, 100.0, 154, 162, 2L, "Thông qua một vài quá trình xử lí có thể trở thành SÚNG BẮN MỰC"),
    PUFFERFISH("pufferfish", "Cá Nóc", 3, false, FishBehavior.DART, BossMechanic.NONE,
        "Mọi Biome · Cả ngày · Mọi thời tiết", "ANY", Time.ANY, Weather.ANY, 0.5, 4.0, 28, 56, 30L, "Có thể sử dụng để nấu thuốc"),
    FLYING_FISH("flying_fish", "Cá Chuồn", 3, false, FishBehavior.BURST, BossMechanic.NONE,
        "Beach · Cả ngày · Mưa", "BEACH", Time.ANY, Weather.RAIN, 0.5, 1.5, 28, 40, 30L, "Thông qua một vài quá trình xử lí có thể trở thành GIÀY"),
    CROCODILE("crocodile", "Cá Sấu Cửa Sông", 4, false, FishBehavior.CHAOS, BossMechanic.NONE,
        "River, Beach, Swamp · Đêm · Mưa", "RIVER|BEACH|SWAMP", Time.NIGHT, Weather.RAIN, 150.0, 300.0, 186, 234, 12L, "Thông qua một vài quá trình xử lí có thể thu được DA CÁ SẤU"),
    FROZEN_COD("frozen_cod", "Cá Tuyết Băng Giá", 4, false, FishBehavior.BURST, BossMechanic.NONE,
        "Frozen River, Frozen Ocean · Hoàng hôn · Mưa", "FROZEN_RIVER|FROZEN_OCEAN", Time.DUSK, Weather.RAIN, 100.0, 125.0, 162, 175, 12L, "Có thể sử dụng để nấu thuốc"),
    ELECTRIC_EEL("electric_eel", "Lươn Điện", 4, false, FishBehavior.BURST, BossMechanic.NONE,
        "Mọi Biome · Đêm · Sấm sét", "ANY", Time.NIGHT, Weather.THUNDER, 5.0, 10.0, 60, 75, 100L, "Có thể sử dụng để cường hóa vũ khí hiệu ứng ĐIỆN"),
    SAWSHARK("sawshark", "Cá Mập Mỏ Cưa", 4, false, FishBehavior.CHAOS, BossMechanic.NONE,
        "Deep Ocean · Ngày · Mưa", "DEEP_OCEAN", Time.DAY, Weather.RAIN, 150.0, 300.0, 186, 234, 12L, "Thông qua một vài quá trình xử lí có thể trở thành VŨ KHÍ"),
    BLUE_RINGED_OCTOPUS("blue_ringed_octopus", "Bạch Tuộc Đốm Xanh", 4, false, FishBehavior.CHAOS, BossMechanic.NONE,
        "Warm Ocean, Deep Ocean · Đêm · Mọi thời tiết", "WARM_OCEAN|DEEP_OCEAN", Time.NIGHT, Weather.ANY, 0.5, 3.0, 28, 50, 150L, "Có thể sử dụng để nấu thuốc"),
    FIRE_CORAL("fire_coral", "San Hô Lửa", 4, false, FishBehavior.SINKER, BossMechanic.NONE,
        "Warm Ocean · Cả ngày · Mọi thời tiết", "WARM_OCEAN", Time.ANY, Weather.ANY, 0.5, 3.0, 28, 50, 200L, "Có thể sử dụng để nấu thuốc"),
    CRIMSON_DRAGONFISH("crimson_dragonfish", "Long Ngư Xích Huyết", 5, true, FishBehavior.CHAOS, BossMechanic.SHRINK_BAR,
        "Swamp · Đêm · Mưa", "SWAMP", Time.NIGHT, Weather.RAIN, 350.0, 500.0, 247, 278, 10L, "Có thể dùng để chế tạo GIÁP XÍCH HUYẾT"),
    GLACIAL_NARWHAL("glacial_narwhal", "Kỳ Lân Băng Giá", 5, true, FishBehavior.CHAOS, BossMechanic.FREEZE_BAR,
        "Frozen River, Frozen Ocean · Đêm · Mưa", "FROZEN_RIVER|FROZEN_OCEAN", Time.NIGHT, Weather.RAIN, 240.0, 720.0, 218, 314, 10L, "Có thể dùng để chế tạo QUYỀN TRƯỢNG BĂNG THUẬT"),
    THUNDERBOLT_LEVIATHAN("thunderbolt_leviathan", "Sấm Rền Thủy Quái", 5, true, FishBehavior.CHAOS, BossMechanic.REVERSE_CONTROLS,
        "Deep Ocean · Cả ngày · Sấm sét", "DEEP_OCEAN", Time.ANY, Weather.THUNDER, 380.0, 1150.0, 254, 367, 6L, "Có thể dùng để chế tạo MJOLNIR"),
    GOLDEN_CORAL_KING("golden_coral_king", "San Hô Hoàng Kim Đế", 5, true, FishBehavior.CHAOS, BossMechanic.DECOY_CLONES,
        "Warm Ocean · Hoàng hôn · Mọi thời tiết", "WARM_OCEAN", Time.DUSK, Weather.ANY, 95.0, 280.0, 160, 229, 21L, "Có thể dùng để làm nguyên liệu HOÀNG KIM NGỌC CỐT; hoặc VƯƠNG MIỆNG ĐẾ VƯƠNG"),
    ABYSSAL_ANCIENT_FISH("abyssal_ancient_fish", "Cổ Ngư Vực Thẩm", 5, true, FishBehavior.CHAOS, BossMechanic.ABYSSAL_DARKNESS,
        "Dripstone Caves · Cả ngày · Mọi thời tiết", "DRIPSTONE", Time.ANY, Weather.ANY, 420.0, 1300.0, 262, 382, 8L, "Có thể dùng để làm nguyên liệu KIM LOẠI CỔ ĐẠI"),
    IMMORTAL_JELLYFISH("immortal_jellyfish", "Thủy Mẫu Luân Hồi", 5, true, FishBehavior.FLOATER, BossMechanic.SAMSARA_CYCLE,
        "Warm Ocean; Lush Cave · Đêm · Mọi thời tiết", "WARM_OCEAN|LUSH", Time.NIGHT, Weather.ANY, 380.0, 1000.0, 254, 350, 6L, "Có thể dùng để nấu thuốc"),
    ASTRAL_MANTA_RAY("astral_manta_ray", "Cá Đuối Thiên Hà", 5, true, FishBehavior.FLOATER, BossMechanic.ASTRAL_DRIFT,
        "Warm Ocean · Ngày · Mưa", "WARM_OCEAN", Time.DAY, Weather.RAIN, 380.0, 1000.0, 254, 350, 6L, "Có thể dùng để chế tạo ÁO CHOÀNG TINH HÀ");

    public enum Time { ANY, DAY, NIGHT, DUSK }
    public enum Weather { ANY, RAIN, THUNDER }

    public final String id;
    public final String viName;
    public final int tier;
    public final boolean isBoss32;
    public final FishBehavior behavior;
    public final BossMechanic bossMechanic;
    public final String habitatDesc;
    private final String habitats;
    private final Time time;
    private final Weather weather;
    public final double minWeightKg;
    public final double maxWeightKg;
    public final int minLengthCm;
    public final int maxLengthCm;
    public final long pricePerKg;
    public final String note;
    public final int baseWeightInTier = 10;

    FishSpecies(String id, String viName, int tier, boolean isBoss32, FishBehavior behavior, BossMechanic bossMechanic,
                String habitatDesc, String habitats, Time time, Weather weather, double minWeightKg, double maxWeightKg,
                int minLengthCm, int maxLengthCm, long pricePerKg, String note) {
        this.id = id;
        this.viName = viName;
        this.tier = tier;
        this.isBoss32 = isBoss32;
        this.behavior = behavior;
        this.bossMechanic = bossMechanic;
        this.habitatDesc = habitatDesc;
        this.habitats = habitats;
        this.time = time;
        this.weather = weather;
        this.minWeightKg = minWeightKg;
        this.maxWeightKg = maxWeightKg;
        this.minLengthCm = minLengthCm;
        this.maxLengthCm = maxLengthCm;
        this.pricePerKg = pricePerKg;
        this.note = note;
    }

    public static FishSpecies byId(String id) {
        if (id == null) return null;
        String norm = id.trim().toLowerCase(Locale.ROOT);
        if (norm.startsWith("smp_fishing:")) {
            norm = norm.substring("smp_fishing:".length());
        }
        for (FishSpecies sp : values()) {
            if (sp.id.equals(norm)) return sp;
        }
        return null;
    }

    public boolean livesInWarmOcean() {
        return habitats.contains("WARM_OCEAN");
    }

    public boolean livesInFrozen() {
        return habitats.contains("FROZEN");
    }

    public boolean isEligible(String biomeId, int y, boolean raining, boolean thundering, long timeOfDay, boolean openWater, boolean requireOpenWaterForBoss) {
        if (isBoss32 && requireOpenWaterForBoss && !openWater) return false;
        long t = ((timeOfDay % 24000L) + 24000L) % 24000L;
        boolean timeOk = switch (time) {
            case ANY -> true;
            case DAY -> t < 12000L;
            case NIGHT -> t >= 13000L && t < 23000L;
            case DUSK -> t >= 11500L && t < 14000L;
        };
        boolean weatherOk = switch (weather) {
            case ANY -> true;
            case RAIN -> raining;
            case THUNDER -> thundering;
        };
        if (!timeOk || !weatherOk) return false;

        String b = biomeId == null ? "" : biomeId.toLowerCase(Locale.ROOT);
        boolean ocean = b.contains("ocean");
        for (String h : habitats.split("\\|")) {
            boolean ok = switch (h) {
                case "ANY" -> true;
                case "OCEAN" -> ocean;
                case "DEEP_OCEAN" -> ocean && b.contains("deep_");
                case "WARM_OCEAN" -> b.endsWith(":warm_ocean") || b.contains("lukewarm_ocean");
                case "FROZEN_OCEAN" -> ocean && b.contains("frozen");
                case "FROZEN_RIVER" -> b.contains("frozen_river");
                case "RIVER" -> b.contains("river");
                case "BEACH" -> b.contains("beach") || b.contains("shore");
                case "SWAMP" -> b.contains("swamp");
                case "DRIPSTONE" -> b.contains("dripstone_caves");
                case "LUSH" -> b.contains("lush_caves");
                default -> false;
            };
            if (ok) return true;
        }
        return false;
    }

    public static String tierName(int tier) {
        return switch (tier) {
            case 1 -> "Thường";
            case 2 -> "Hiếm";
            case 3 -> "Sử thi";
            case 4 -> "Cổ đại";
            case 5 -> "Boss Huyền thoại";
            default -> "Thường";
        };
    }

    public static int tierBorderColor(int tier) {
        return switch (tier) {
            case 1 -> 0xFF2E3A56;
            case 2 -> 0xFF36BAF2;
            case 3 -> 0xFFC083FC;
            case 4 -> 0xFFFF395A;
            case 5 -> 0xFFFED602;
            default -> 0xFF2E3A56;
        };
    }
}
