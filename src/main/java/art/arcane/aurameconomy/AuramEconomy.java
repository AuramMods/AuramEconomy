package art.arcane.aurameconomy;

import art.arcane.aurameconomy.emc.EmcCommands;
import art.arcane.aurameconomy.emc.EmcProbe;
import art.arcane.aurameconomy.emc.extract.EmcCensus;
import art.arcane.aurameconomy.emc.projecte.EmcEconomyNetwork;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;

@Mod(AuramEconomy.MOD_ID)
public final class AuramEconomy {
    public static final String MOD_ID = "aurameconomy";

    public AuramEconomy() {
        EmcEconomyNetwork.register();
        MinecraftForge.EVENT_BUS.register(new EmcCommands());
        MinecraftForge.EVENT_BUS.register(new EmcCensus.Ticker());
        MinecraftForge.EVENT_BUS.register(new EmcEconomyNetwork.Listener());
        MinecraftForge.EVENT_BUS.register(new EmcProbe.Ticker());
    }
}
