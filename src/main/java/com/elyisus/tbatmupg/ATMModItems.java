package com.elyisus.tbatmupg;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.elyisus.tbatmupg.tbatmupg.MODID;

public class ATMModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(MODID);

    public static final DeferredItem<ATMTierUpgrade> ALLTHEMODIUM_TIER_UPGRADE = ITEMS.register("allthemodium_tier_upgrade",
            () -> new ATMTierUpgrade(new Item.Properties().stacksTo(8)
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("tbatmupg", "allthemodium_tier_upgrade"))),
                    ATMTierUpgrade.ATMUpgrade.ALLTHEMODIUM_TIER_UPGRADE));

    public static final DeferredItem<ATMTierUpgrade> VIBRANIUM_TIER_UPGRADE = ITEMS.register("vibranium_tier_upgrade",
            () -> new ATMTierUpgrade(new Item.Properties().stacksTo(4)
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("tbatmupg", "vibranium_tier_upgrade"))),
                    ATMTierUpgrade.ATMUpgrade.VIBRANIUM_TIER_UPGRADE));

    public static final DeferredItem<ATMTierUpgrade> UNOBTAINIUM_TIER_UPGRADE = ITEMS.register("unobtainium_tier_upgrade",
            () -> new ATMTierUpgrade(new Item.Properties().stacksTo(2)
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("tbatmupg", "unobtainium_tier_upgrade"))),
                    ATMTierUpgrade.ATMUpgrade.UNOBTAINIUM_TIER_UPGRADE));

    public static void register(IEventBus reg) {
        ITEMS.register(reg);
    }
}
