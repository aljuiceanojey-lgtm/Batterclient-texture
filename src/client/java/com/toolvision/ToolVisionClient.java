package com.toolvision;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;

public class ToolVisionClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        ToolVisionConfig.load();
    }

    /** Sword, pickaxe or axe, detected by item id (works for modded ones too). */
    public static boolean isTool(ItemStack stack) {
        if (stack.isEmpty()) return false;
        String id = Registries.ITEM.getId(stack.getItem()).getPath();
        return id.endsWith("_sword") || id.endsWith("_pickaxe") || id.endsWith("_axe");
    }
}
