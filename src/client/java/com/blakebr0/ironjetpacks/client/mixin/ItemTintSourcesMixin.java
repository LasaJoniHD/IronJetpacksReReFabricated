package com.blakebr0.ironjetpacks.client.mixin;

import com.blakebr0.ironjetpacks.IronJetpacks;
import com.blakebr0.ironjetpacks.client.color.ItemColors;
import com.mojang.serialization.MapCodec;
import net.minecraft.client.color.item.ItemTintSource;
import net.minecraft.client.color.item.ItemTintSources;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemTintSources.class)
public abstract class ItemTintSourcesMixin {
    @Inject(method = "bootstrap", at = @At("TAIL"))
    private static void ironjetpacks$registerItemColors(WritableRegistry<MapCodec<? extends ItemTintSource>> registry, CallbackInfo info) {
        Registry.register(registry, IronJetpacks.id("item_colors"), ItemColors.MAP_CODEC);
    }
}
