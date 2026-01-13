package com.blamejared.quickcrafting;

import com.hypixel.hytale.codec.Codec;
import com.hypixel.hytale.codec.KeyedCodec;
import com.hypixel.hytale.codec.builder.BuilderCodec;
import com.hypixel.hytale.codec.validation.validator.RangeValidator;

public class QuickCraftingConfig {

    public static final BuilderCodec<QuickCraftingConfig> CODEC = BuilderCodec.<QuickCraftingConfig>builder(QuickCraftingConfig.class, QuickCraftingConfig::new)
            .append(new KeyedCodec<>("CraftingModifier", Codec.FLOAT), QuickCraftingConfig::craftingModifier, QuickCraftingConfig::craftingModifier)
            .addValidator(new RangeValidator<>(0.0f, Float.MAX_VALUE, true))
            .documentation("A modifier to apply to the crafting speed")
            .add()
            .append(new KeyedCodec<>("ModifyProcessing", Codec.BOOLEAN), QuickCraftingConfig::modifyProcessing, QuickCraftingConfig::modifyProcessing)
            .documentation("Should processing recipes be affected")
            .add()
            .build();

    private float craftingModifier = 0.0f;
    private boolean modifyProcessing = false;

    public float craftingModifier() {
        return craftingModifier;
    }

    public void craftingModifier(float craftingModifier) {
        this.craftingModifier = craftingModifier;
    }

    public boolean modifyProcessing() {
        return modifyProcessing;
    }

    public void modifyProcessing(boolean modifyProcessing) {
        this.modifyProcessing = modifyProcessing;
    }
}
