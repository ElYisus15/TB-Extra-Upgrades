package com.elyisus.tbatmupg;

import com.tiviacz.travelersbackpack.inventory.Tiers;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

public class ATMTiers extends Tiers {
    public static final Tier ALLTHEMODIUM = new ATMTier("allthemodium", (11 * 10), 6, 6, 2000);
    public static final Tier VIBRANIUM = new ATMTier("vibranium", (11 * 12), 6, 6, 3000);
    public static final Tier UNOBTAINIUM = new ATMTier("unobtainium", (11 * 14), 7, 7, 5000);

    public static class ATMTier extends Tier {
        public ATMTier(String name, int storageSlots, int upgradeSlots, int toolSlots, int tankCapacityPerRow) {
            super(name, storageSlots, upgradeSlots, toolSlots, tankCapacityPerRow);
        }

        public int getStorageSlots() {
            if (this == ALLTHEMODIUM)
                return ATM_TB_Config.SERVER.atmBackpackSettings.allthemodium.inventorySlotCount.get();
            if (this == VIBRANIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.vibranium.inventorySlotCount.get();
            if (this == UNOBTAINIUM)
                return ATM_TB_Config.SERVER.atmBackpackSettings.unobtainium.inventorySlotCount.get();
            return this.storageSlots;
        }

        public int getUpgradeSlots() {
            if (this == ALLTHEMODIUM)
                return ATM_TB_Config.SERVER.atmBackpackSettings.allthemodium.upgradeSlotCount.get();
            if (this == VIBRANIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.vibranium.upgradeSlotCount.get();
            if (this == UNOBTAINIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.unobtainium.upgradeSlotCount.get();
            return this.upgradeSlots;
        }

        public int getToolSlots() {
            if (this == ALLTHEMODIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.allthemodium.toolSlotCount.get();
            if (this == VIBRANIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.vibranium.toolSlotCount.get();
            if (this == UNOBTAINIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.unobtainium.toolSlotCount.get();
            return this.toolSlots;
        }

        public int getTankCapacityPerRow() {
            if (this == ALLTHEMODIUM)
                return ATM_TB_Config.SERVER.atmBackpackSettings.allthemodium.tankCapacityPerRow.get();
            if (this == VIBRANIUM) return ATM_TB_Config.SERVER.atmBackpackSettings.vibranium.tankCapacityPerRow.get();
            if (this == UNOBTAINIUM)
                return ATM_TB_Config.SERVER.atmBackpackSettings.unobtainium.tankCapacityPerRow.get();
            return this.tankCapacityPerRow;
        }

        public Tier getNextTier() {
            if (this == NETHERITE) return ALLTHEMODIUM;
            if (this == ALLTHEMODIUM) return VIBRANIUM;
            if (this == VIBRANIUM) return UNOBTAINIUM;
            return LEATHER;
        }

        public int getOrdinal() {
            if (this == ALLTHEMODIUM) return 5;
            if (this == VIBRANIUM) return 6;
            if (this == UNOBTAINIUM) return 7;
            return -1;
        }

        public Item getTierUpgradeIngredient() {
            if (this == NETHERITE) return ATMModItems.ALLTHEMODIUM_TIER_UPGRADE.get();
            if (this == ALLTHEMODIUM) return ATMModItems.VIBRANIUM_TIER_UPGRADE.get();
            if (this == VIBRANIUM) return ATMModItems.UNOBTAINIUM_TIER_UPGRADE.get();
            return Items.AIR;
        }
    }
}
