package me.roundaround.experienceprogress.mixin;

import com.mojang.datafixers.util.Pair;
import me.roundaround.allay.api.MixinEnv;
import me.roundaround.experienceprogress.client.ExperienceProgressHud;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Hud.class)
@MixinEnv(MixinEnv.Env.CLIENT)
public abstract class GuiMixin {
  @Shadow
  @Final
  private Minecraft minecraft;

  @Shadow
  private Pair<?, ContextualBar> contextualInfoBar;

  // NeoForge splits extractHotbarAndDecorations into one method per GuiLayer; the
  // ContextualBar.extractExperienceLevel call site lives in extractExperienceLevel there.
  // Forge never reaches either call site; its subproject adds a GUI layer instead.
  @Inject(
      method = {"extractHotbarAndDecorations", "extractExperienceLevel"}, at = @At(
      value = "INVOKE",
      target = "Lnet/minecraft/client/gui/contextualbar/ContextualBar;extractExperienceLevel" +
               "(Lnet/minecraft/client/gui/GuiGraphicsExtractor;Lnet/minecraft/client/gui/Font;I)V"
  )
  )
  private void onDrawExperienceLevel(GuiGraphicsExtractor context, DeltaTracker tickCounter, CallbackInfo ci) {
    ExperienceProgressHud.extract(context, this.minecraft, this.contextualInfoBar.getSecond());
  }
}
