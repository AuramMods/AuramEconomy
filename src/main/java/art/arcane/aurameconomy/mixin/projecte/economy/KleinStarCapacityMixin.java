package art.arcane.aurameconomy.mixin.projecte.economy;

import art.arcane.aurameconomy.EconomyConfig;
import art.arcane.aurameconomy.emc.EmcEconomy;
import moze_intel.projecte.utils.EMCHelper;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = EMCHelper.class, remap = false)
abstract class KleinStarCapacityMixin {
    @Inject(method = "getKleinStarMaxEmc", at = @At("RETURN"), cancellable = true)
    private static void auram$capacity(ItemStack stack, CallbackInfoReturnable<Long> cir) {
        cir.setReturnValue(EmcEconomy.scaledLong(cir.getReturnValueJ(), () -> EconomyConfig.SERVER.kleinStarMultiplier.get()));
    }
}
