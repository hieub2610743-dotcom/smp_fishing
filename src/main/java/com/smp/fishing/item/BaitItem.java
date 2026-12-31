package com.smp.fishing.item;

import com.smp.fishing.model.BaitType;
import net.minecraft.client.item.TooltipContext;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.world.World;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class BaitItem extends Item {
    public final BaitType type;

    public BaitItem(BaitType type, Settings settings) {
        super(settings);
        this.type = type;
    }

    @Override
    public void appendTooltip(ItemStack stack, @Nullable World world, List<Text> tooltip, TooltipContext context) {
        tooltip.add(Text.literal("§8[Mồi bậc " + type.tier + "] · Cầm ở tay còn lại khi câu"));
        tooltip.add(Text.literal("§b" + type.effect));
    }
}
