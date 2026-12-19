package art.arcane.aurameconomy.mixin.projecte.economy;

import art.arcane.aurameconomy.EconomyConfig;
import art.arcane.aurameconomy.emc.EmcEconomy;
import moze_intel.projecte.gameObjs.entity.EntityMobRandomizer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(value = EntityMobRandomizer.class, remap = false)
abstract class MobRandomizerCostMixin {
    @ModifyArg(method = "*", at = @At(value = "INVOKE", target = "Lmoze_intel/projecte/utils/EMCHelper;consumePlayerFuel(Lnet/minecraft/world/entity/player/Player;J)J"), index = 1)
    private long auram$scaledCost(long amount) {
        return EmcEconomy.scaledLong(amount, () -> EconomyConfig.SERVER.itemCostMultiplier.get());
    }
}
