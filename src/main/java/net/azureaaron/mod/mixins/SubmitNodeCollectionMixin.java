package net.azureaaron.mod.mixins;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;

import net.azureaaron.mod.config.AaronModConfigManager;
import net.azureaaron.mod.features.TextReplacer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollection;
import net.minecraft.client.renderer.feature.TextFeatureRenderer;
import net.minecraft.util.FormattedCharSequence;

@Mixin(SubmitNodeCollection.class)
public class SubmitNodeCollectionMixin {

	@WrapOperation(method = "nameTag", at = @At(value = "NEW", target = "net/minecraft/client/renderer/feature/TextFeatureRenderer$Content$Text"))
	private static TextFeatureRenderer.Content.Text aaronMod$shadowedNametags(float x, float y, FormattedCharSequence string, boolean dropShadow, int colour, int backgroundColour, int outlineColour, Operation<TextFeatureRenderer.Content.Text> operation) {
		dropShadow = AaronModConfigManager.get().uiAndVisuals.nameTags.shadowedNameTags;
		backgroundColour = (AaronModConfigManager.get().uiAndVisuals.nameTags.hideNameTagBackground) ? 0 : backgroundColour;

		if (AaronModConfigManager.get().textReplacer.enableTextReplacer) {
			x = -Minecraft.getInstance().font.width(TextReplacer.visuallyReplaceText(string)) >> 1; // Fix x offset
		}

		return operation.call(x, y, string, dropShadow, colour, backgroundColour, outlineColour);
	}
}
