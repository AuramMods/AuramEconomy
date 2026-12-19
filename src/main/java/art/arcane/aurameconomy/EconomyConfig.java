package art.arcane.aurameconomy;

import net.minecraftforge.common.ForgeConfigSpec;

public final class EconomyConfig {
    public static volatile Server SERVER = new ForgeConfigSpec.Builder().configure(Server::new).getLeft();

    private EconomyConfig() {}

    public static void define(ForgeConfigSpec.Builder builder) {
        SERVER = new Server(builder);
    }

    public static final class Server {
        public final ForgeConfigSpec.DoubleValue condenserMk1Yield;
        public final ForgeConfigSpec.DoubleValue condenserMk2Yield;
        public final ForgeConfigSpec.DoubleValue collectorMultiplier;
        public final ForgeConfigSpec.DoubleValue collectorMk1Multiplier;
        public final ForgeConfigSpec.DoubleValue collectorMk2Multiplier;
        public final ForgeConfigSpec.DoubleValue collectorMk3Multiplier;
        public final ForgeConfigSpec.DoubleValue relayMultiplier;
        public final ForgeConfigSpec.DoubleValue kleinStarMultiplier;
        public final ForgeConfigSpec.DoubleValue itemCostMultiplier;
        public final ForgeConfigSpec.DoubleValue heatMultiplier;

        private Server(ForgeConfigSpec.Builder builder) {
            condenserMk1Yield = builder.comment("Fraction of incoming EMC retained by Energy Condensers MK1.")
                    .defineInRange("projecte.condenserMk1Yield", 0.60, 0.05, 1.0);
            condenserMk2Yield = builder.comment("Fraction of incoming EMC retained by Energy Condensers MK2.")
                    .defineInRange("projecte.condenserMk2Yield", 0.85, 0.05, 1.0);
            builder.comment("ProjectE's fixed EMC amounts are tied to the computed economy: each stock amount is scaled by",
                    "v(diamond) / 8192, so it buys the same number of diamonds as stock ProjectE, then by these multipliers.").push("projecte.economy");
            collectorMultiplier = builder.comment("Global Energy Collector output multiplier (0.5 keeps Auram's halved collectors).")
                    .defineInRange("collectorMultiplier", 0.5, 0.0, 100.0);
            collectorMk1Multiplier = builder.defineInRange("collectorMk1Multiplier", 1.0, 0.0, 100.0);
            collectorMk2Multiplier = builder.defineInRange("collectorMk2Multiplier", 1.0, 0.0, 100.0);
            collectorMk3Multiplier = builder.defineInRange("collectorMk3Multiplier", 1.0, 0.0, 100.0);
            relayMultiplier = builder.comment("Relay transfer rate, storage and bonus multiplier.")
                    .defineInRange("relayMultiplier", 1.0, 0.0, 100.0);
            kleinStarMultiplier = builder.comment("Klein Star capacity multiplier.")
                    .defineInRange("kleinStarMultiplier", 1.0, 0.0, 100.0);
            itemCostMultiplier = builder.comment("Multiplier for EMC that ProjectE items and tools spend.")
                    .defineInRange("itemCostMultiplier", 1.0, 0.0, 100.0);
            heatMultiplier = builder.comment("Collector and condenser heat per diamond of EMC. 2 doubles heat build-up.")
                    .defineInRange("heatMultiplier", 1.0, 0.0, 100.0);
            builder.pop(2);
        }
    }
}
