package com.smp.fishing.item;

import com.smp.fishing.model.RodType;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.FishingRodItem;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class RodItem extends FishingRodItem {
    public final RodType type;

    public RodItem(RodType type, Settings settings) {
        super(settings);
        this.type = type;
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("§8[Cần bậc " + type.tier + "]"));
        tooltip.add(Text.literal("§7Tải trọng: §e" + (int) type.loadKg + " kg"));
        tooltip.add(Text.literal("§b" + type.effect));
    }
}
