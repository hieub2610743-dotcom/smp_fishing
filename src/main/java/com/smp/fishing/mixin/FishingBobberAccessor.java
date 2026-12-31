package com.smp.fishing.mixin;

import net.minecraft.entity.projectile.FishingBobberEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(FishingBobberEntity.class)
public interface FishingBobberAccessor {
    @Accessor("hookCountdown")
    int smpFishing$getHookCountdown();

    @Accessor("waitCountdown")
    int smpFishing$getWaitCountdown();

    @Accessor("waitCountdown")
    void smpFishing$setWaitCountdown(int value);
}
