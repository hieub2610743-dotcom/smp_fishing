package com.smp.fishing.service;

import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.MinecraftServer;
import net.minecraft.world.PersistentState;

/** Đếm pity của mồi boss, lưu theo thế giới. */
public class PityState extends PersistentState {
    private NbtCompound data = new NbtCompound();

    public static PityState of(MinecraftServer server) {
        return server.getOverworld().getPersistentStateManager().getOrCreate(nbt -> {
            PityState s = new PityState();
            s.data = nbt.getCompound("pity");
            return s;
        }, PityState::new, "smp_fishing_pity");
    }

    public int get(String key) {
        return data.getInt(key);
    }

    public void set(String key, int value) {
        data.putInt(key, value);
        markDirty();
    }

    @Override
    public NbtCompound writeNbt(NbtCompound nbt) {
        nbt.put("pity", data);
        return nbt;
    }
}
