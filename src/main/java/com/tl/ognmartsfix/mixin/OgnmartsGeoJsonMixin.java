package com.tl.ognmartsfix.mixin;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.ResourceManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * ognmarts 0.1.6-beta ships five Bedrock geometry files with format_version
 * 1.21.0 / 1.21.20, while LioLib 0.0.2 only accepts 1.12.0.
 *
 * <p>This mixin runs before LioLib deserializes the JSON and downgrades only
 * the format_version field. It does not copy, replace or redistribute any of
 * the original mod's assets; the original stream is still read at runtime.</p>
 */
@Mixin(targets = "net.liopyu.liolib.loading.FileLoader")
public abstract class OgnmartsGeoJsonMixin {
    private static final Logger LOGGER = LogManager.getLogger("ognmartsfix");
    private static final Pattern FORMAT_VERSION =
            Pattern.compile("(\"format_version\"\\s*:\\s*\")1\\.21(?:\\.[0-9]+)?(\")");

    @Inject(method = "getFileContents", at = @At("RETURN"), cancellable = true, require = 0)
    private static void ognmartsfix$downgradeGeometryVersion(
            ResourceLocation id,
            ResourceManager resourceManager,
            CallbackInfoReturnable<String> cir) {
        if (!"ognmarts".equals(id.getNamespace())) {
            return;
        }
        if (!id.getPath().startsWith("geo/")) {
            return;
        }

        String json = cir.getReturnValue();
        if (json == null) {
            return;
        }

        Matcher matcher = FORMAT_VERSION.matcher(json);
        if (!matcher.find()) {
            return;
        }

        String replacement = matcher.group(1) + "1.12.0" + matcher.group(2);
        cir.setReturnValue(matcher.replaceFirst(Matcher.quoteReplacement(replacement)));
        LOGGER.info("[ognmartsfix] downgraded geometry format_version for {}", id);
    }
}
