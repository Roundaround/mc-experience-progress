package me.roundaround.experienceprogress.forge;

import me.roundaround.experienceprogress.client.ExperienceProgressHud;
import me.roundaround.experienceprogress.generated.Constants;
import me.roundaround.experienceprogress.mixin.GuiAccessor;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import net.minecraft.resources.Identifier;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;
import net.minecraftforge.client.gui.overlay.ForgeLayeredDraw;

// Forge 64+ (26.1.2) draws the experience level from its own layer, so GuiMixin's call site never runs there.
public final class ExperienceProgressForgeClient {
  private static final Identifier LAYER_ID = Identifier.fromNamespaceAndPath(Constants.MOD_ID, "progress");
  // ForgeLayeredDraw.EXPERIENCE_LEVEL, which Forge 62 (26.1) doesn't have.
  private static final Identifier EXPERIENCE_LEVEL = Identifier.withDefaultNamespace("experience_level");

  private ExperienceProgressForgeClient() {}

  public static void init() {
    AddGuiOverlayLayersEvent.BUS.addListener((event) -> {
      ForgeLayeredDraw root = event.getLayeredDraw();
      // Forge 62 draws the whole hotbar from one layer, where GuiMixin already draws the numbers.
      if (root.locateStack(ForgeLayeredDraw.HOTBAR_AND_DECOS)
          .map((stack) -> stack.getLayer(EXPERIENCE_LEVEL))
          .isEmpty()) {
        return;
      }
      root.addAbove(ForgeLayeredDraw.HOTBAR_AND_DECOS, LAYER_ID, EXPERIENCE_LEVEL, (graphics, _) -> extract(graphics))
          .addConditionTo(ForgeLayeredDraw.HOTBAR_AND_DECOS, LAYER_ID,
              ExperienceProgressForgeClient::showsExperienceLevel);
    });
  }

  private static void extract(GuiGraphicsExtractor graphics) {
    Minecraft minecraft = Minecraft.getInstance();
    ContextualBarRenderer bar = ((GuiAccessor) minecraft.gui).experienceprogress$getContextualInfoBar().getRight();
    ExperienceProgressHud.extract(graphics, minecraft, bar);
  }

  // Same condition Forge puts on its EXPERIENCE_LEVEL layer.
  private static boolean showsExperienceLevel() {
    Minecraft minecraft = Minecraft.getInstance();
    return minecraft.gameMode.hasExperience() && minecraft.player.experienceLevel > 0;
  }
}
