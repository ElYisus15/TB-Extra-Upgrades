package com.elyisus.tbatmupg;

import com.tiviacz.travelersbackpack.config.TravelersBackpackConfig;
import net.neoforged.neoforge.common.ModConfigSpec;
import org.apache.commons.lang3.tuple.Pair;

public class ATM_TB_Config extends TravelersBackpackConfig {
    public static class Server {

        public final ATMBackpackSettings atmBackpackSettings;

        Server(final ModConfigSpec.Builder builder) {
            builder.comment("ATMTB Server config settings").push("server");
            atmBackpackSettings = new ATMBackpackSettings(builder, "atmBackpackSettings");
            builder.pop();
        }

        public static class ATMBackpackSettings {
            public final ATMBackpackSettings.ATMTierConfig allthemodium;
            public final ATMBackpackSettings.ATMTierConfig vibranium;
            public final ATMBackpackSettings.ATMTierConfig unobtainium;

            ATMBackpackSettings (final ModConfigSpec.Builder builder, final String path) {
                builder.push(path);
                allthemodium = new ATMBackpackSettings.ATMTierConfig(builder, "Allthemodium", 110, 6, 6, 2000);
                vibranium = new ATMBackpackSettings.ATMTierConfig(builder, "Vibranium", 132, 6, 6, 3000);
                unobtainium = new ATMBackpackSettings.ATMTierConfig(builder, "Unobtainium", 154, 7, 7, 5000);
            }

            public static class ATMTierConfig extends TravelersBackpackConfig.Server.BackpackSettings.TierConfig {
                public ATMTierConfig(ModConfigSpec.Builder builder, String tier, int inventorySlotCountDefault, int upgradeSlotCountDefault, int toolSlotCountDefault, int tankCapacityPerRowDefault) {
                    super(builder, tier, inventorySlotCountDefault, upgradeSlotCountDefault, toolSlotCountDefault, tankCapacityPerRowDefault);
                }
            }
        }
    }
    public static final ModConfigSpec serverSpec;
    public static final Server SERVER;

    static {
        final Pair<Server, ModConfigSpec> specPair = new ModConfigSpec.Builder().configure(Server::new);
        serverSpec = specPair.getRight();
        SERVER = specPair.getLeft();
    }
}