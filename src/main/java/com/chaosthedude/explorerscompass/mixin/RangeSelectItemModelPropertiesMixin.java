package com.chaosthedude.explorerscompass.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.chaosthedude.explorerscompass.ExplorersCompass;
import com.chaosthedude.explorerscompass.util.ExplorersCompassAngle;
import com.mojang.serialization.MapCodec;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperties;
import net.minecraft.client.renderer.item.properties.numeric.RangeSelectItemModelProperty;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;

@Environment(EnvType.CLIENT)
@Mixin(RangeSelectItemModelProperties.class)
public class RangeSelectItemModelPropertiesMixin {

	@Inject(method = "bootstrap(Lnet/minecraft/core/WritableRegistry;)V", at = @At(value = "TAIL"))
	private static void registerCompassProperty(WritableRegistry<MapCodec<? extends RangeSelectItemModelProperty>> registry, CallbackInfo info) {
		Registry.register(registry, Identifier.fromNamespaceAndPath(ExplorersCompass.MODID, "angle"), ExplorersCompassAngle.MAP_CODEC);
	}

}

