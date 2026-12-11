package me.roundaround.experienceprogress.forge;

import me.roundaround.experienceprogress.client.ExperienceProgressHud;
import me.roundaround.experienceprogress.generated.Constants;
import me.roundaround.experienceprogress.mixin.HudAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import net.minecraft.resources.Identifier;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;

// Forge draws the experience level from its own layer, so GuiMixin's call site never runs here.
public final class ExperienceProgressForgeClient {
  private static final Identifier LAYER_ID = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "progress");

  private ExperienceProgressForgeClient() {}

  public static void init() {
    AddGuiOverlayLayersEvent.BUS.addListener((event) -> event.getLayeredDraw()
        .addAbove(ForgeLayeredDraw.HOTBAR_AND_DECOS, LAYER_ID, ForgeLayeredDraw.EXPERIENCE_LEVEL,
            (graphics, _) -> extract(graphics))
        .addConditionTo(ForgeLayeredDraw.HOTBAR_AND_DECOS, LAYER_ID,
            ExperienceProgressForgeClient::showsExperienceLevel));
  }

  private static void extract(GuiGraphicsExtractor graphics) {
    Minecraft minecraft = Minecraft.getInstance();
    ContextualBar bar = ((HudAccessor) minecraft.gui.hud).experienceprogress$getContextualInfoBar().getSecond();
    ExperienceProgressHud.extract(graphics, minecraft, bar);
  }

  // Same condition Forge puts on its EXPERIENCE_LEVEL layer.
  private static boolean showsExperienceLevel() {
    Minecraft minecraft = Minecraft.getInstance();
    return minecraft.gameMode.hasExperience() && minecraft.player.experienceLevel > 0;
  }
}
