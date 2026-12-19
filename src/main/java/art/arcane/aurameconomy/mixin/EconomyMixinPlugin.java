package art.arcane.aurameconomy.mixin;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;
import org.spongepowered.asm.service.MixinService;

import java.io.IOException;
import java.util.List;
import java.util.Set;

public final class EconomyMixinPlugin implements IMixinConfigPlugin {
    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (!mixinClassName.startsWith("art.arcane.aurameconomy.mixin.projecte.")) return true;
        try {
            var provider = MixinService.getService().getBytecodeProvider();
            if (mixinClassName.endsWith(".EmcHeatRadiationMixin")) {
                provider.getClassNode("nc.radiation.ChunkRadiationSource");
            }
            provider.getClassNode("moze_intel.projecte.PECore");
            return true;
        } catch (ClassNotFoundException missing) {
            return false;
        } catch (IOException failure) {
            throw new IllegalStateException("Cannot read ProjectE dependencies for " + mixinClassName, failure);
        }
    }

    @Override public void onLoad(String mixinPackage) { }
    @Override public String getRefMapperConfig() { return null; }
    @Override public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) { }
    @Override public List<String> getMixins() { return null; }
    @Override public void preApply(String target, ClassNode node, String name, IMixinInfo info) { }
    @Override public void postApply(String target, ClassNode node, String name, IMixinInfo info) { }
}
