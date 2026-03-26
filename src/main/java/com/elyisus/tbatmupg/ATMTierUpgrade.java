package com.elyisus.tbatmupg;

import com.tiviacz.travelersbackpack.inventory.Tiers;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;

import java.util.List;

public class ATMTierUpgrade extends Item {
    public final ATMUpgrade ATMtype;

    public ATMTierUpgrade(Properties pProperties, ATMUpgrade ATMtype) {
        super(pProperties);
        this.ATMtype = ATMtype;
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        switch(ATMtype) {
            case ALLTHEMODIUM_TIER_UPGRADE:
                tooltipComponents.add(Component.translatable("item.travelersbackpack.tier_upgrade_tooltip", new Object[]{Tiers.NETHERITE.getName()}).withStyle(ChatFormatting.BLUE));
                break;
            case VIBRANIUM_TIER_UPGRADE:
                tooltipComponents.add(Component.translatable("item.travelersbackpack.tier_upgrade_tooltip", new Object[]{ATMTiers.ALLTHEMODIUM.getName()}).withStyle(ChatFormatting.BLUE));
                break;
            case UNOBTAINIUM_TIER_UPGRADE:
                tooltipComponents.add(Component.translatable("item.travelersbackpack.tier_upgrade_tooltip", new Object[]{ATMTiers.VIBRANIUM.getName()}).withStyle(ChatFormatting.BLUE));
                break;
        }
    }

    public enum ATMUpgrade {
        ALLTHEMODIUM_TIER_UPGRADE,
        VIBRANIUM_TIER_UPGRADE,
        UNOBTAINIUM_TIER_UPGRADE
    }
}
