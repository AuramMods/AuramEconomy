package art.arcane.aurameconomy.compat.projecte;

import art.arcane.aurameconomy.EconomyConfig;
import moze_intel.projecte.gameObjs.block_entities.CondenserMK2BlockEntity;

import java.math.BigDecimal;
import java.math.BigInteger;

public interface ThermalCondenser extends ThermalEmcMachine {
    CondenserIntake auram$condenserIntake();

    default BigDecimal auram$condenserYield() {
        var server = EconomyConfig.SERVER;
        return BigDecimal.valueOf(this instanceof CondenserMK2BlockEntity
                ? server.condenserMk2Yield.get() : server.condenserMk1Yield.get());
    }

    default void auram$heatFromIntake(BigInteger gross) {
        auram$machineHeat().thermals().addEmc(gross, this instanceof CondenserMK2BlockEntity
                ? EmcThermals.MK2_HEAT_PER_EMC : EmcThermals.MK1_HEAT_PER_EMC);
    }
}
