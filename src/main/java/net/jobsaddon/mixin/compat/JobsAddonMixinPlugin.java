package net.jobsaddon.mixin.compat;

import java.util.List;
import java.util.Set;

import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

public class JobsAddonMixinPlugin implements IMixinConfigPlugin {

    private static boolean isModLoaded(String modId) {
        // Try Fabric first
        try {
            Class<?> fabricLoader = Class.forName("net.fabricmc.loader.api.FabricLoader");
            Object instance = fabricLoader.getMethod("getInstance").invoke(null);
            return (boolean) instance.getClass().getMethod("isModLoaded", String.class).invoke(instance, modId);
        } catch (Exception ignored) {}

        // Try NeoForge
        try {
            Class<?> modList = Class.forName("net.neoforged.fml.ModList");
            Object instance = modList.getMethod("get").invoke(null);
            return (boolean) instance.getClass().getMethod("isLoaded", String.class).invoke(instance, modId);
        } catch (Exception ignored) {}

        // Try Forge legacy
        try {
            Class<?> modList = Class.forName("net.minecraftforge.fml.ModList");
            Object instance = modList.getMethod("get").invoke(null);
            return (boolean) instance.getClass().getMethod("isLoaded", String.class).invoke(instance, modId);
        } catch (Exception ignored) {}

        return false;
    }

    @Override
    public void onLoad(String mixinPackage) {}

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if ((mixinClassName.contains("TomatoBushCropBlockMixin") || mixinClassName.contains("CookingPotResultSlotMixin"))
                && !isModLoaded("farmersdelight"))
            return false;
        if (mixinClassName.contains("BlockWrapperMixin")
                && !isModLoaded("fallingtree"))
            return false;
        if ((mixinClassName.contains("ScytheItemMixin") || mixinClassName.contains("MacheteItemMixin"))
                && !isModLoaded("harvest_scythes"))
            return false;
        if (mixinClassName.contains("MobEntityMixin")
                && isModLoaded("rpgz"))
            return false;
        if (mixinClassName.contains("DynamicTreesFallingTreeMixin")
                && !isModLoaded("dynamictrees"))
            return false;
        if (mixinClassName.contains("KineticBlockMixin")
                && !isModLoaded("create"))
            return false;

        return true;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {}

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {}
}