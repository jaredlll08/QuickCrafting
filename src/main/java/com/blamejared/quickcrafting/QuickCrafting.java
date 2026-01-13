package com.blamejared.quickcrafting;

import com.hypixel.hytale.assetstore.event.LoadedAssetsEvent;
import com.hypixel.hytale.assetstore.map.DefaultAssetMap;
import com.hypixel.hytale.protocol.BenchRequirement;
import com.hypixel.hytale.protocol.BenchType;
import com.hypixel.hytale.server.core.asset.type.item.config.CraftingRecipe;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import com.hypixel.hytale.server.core.util.Config;

import javax.annotation.Nonnull;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.VarHandle;

public class QuickCrafting extends JavaPlugin {

    private static final VarHandle CRAFTING_RECIPE_TIME = make(() -> {
        MethodHandles.Lookup lookup = MethodHandles.lookup();
        MethodHandles.Lookup privateLookup = MethodHandles.privateLookupIn(CraftingRecipe.class, lookup);

        return privateLookup.findVarHandle(
                CraftingRecipe.class,
                "timeSeconds", float.class);
    });


    public final Config<QuickCraftingConfig> config;

    public QuickCrafting(@Nonnull JavaPluginInit init) {
        super(init);
        config = this.withConfig(QuickCraftingConfig.CODEC);
    }


    @Override
    protected void setup() {
        super.setup();
        // Generate the config
        this.config.save();
        this.getEventRegistry().register((short) -32, LoadedAssetsEvent.class, CraftingRecipe.class, this::onRecipeLoad);
    }

    private void onRecipeLoad(LoadedAssetsEvent<String, CraftingRecipe, DefaultAssetMap<String, CraftingRecipe>> event) {
        outer:
        for (CraftingRecipe recipe : event.getLoadedAssets().values()) {
            if (!this.config.get().modifyProcessing() && recipe.getBenchRequirement() != null) {
                for (BenchRequirement benchRequirement : recipe.getBenchRequirement()) {
                    if (benchRequirement.type == BenchType.Processing) {
                        continue outer;
                    }
                }
            }
            CRAFTING_RECIPE_TIME.set(recipe, recipe.getTimeSeconds() * this.config.get().craftingModifier());
        }
    }


    private static <T> T make(ExceptionalSupplier<T> func) {
        try {
            return func.get();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    private interface ExceptionalSupplier<R> {
        R get() throws Exception;
    }
}
