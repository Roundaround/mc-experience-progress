package me.roundaround.experienceprogress.client;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import net.minecraft.util.CommonColors;

public final class ExperienceProgressHud {
  private ExperienceProgressHud() {}

  public static void extract(GuiGraphicsExtractor context, Minecraft minecraft, ContextualBarRenderer bar) {
    if (!minecraft.debugEntries.isCurrentlyEnabled(ExperienceProgressClient.DEBUG_HUD_ENTRY_IDENTIFIER) ||
        minecraft.player == null) {
      return;
    }

    int experienceNeeded = minecraft.player.getXpNeededForNextLevel();
    float currentProgress = minecraft.player.experienceProgress;
    int currentExperience = Math.round(currentProgress * experienceNeeded);

    int x = bar.left(minecraft.getWindow());
    int y = bar.top(minecraft.getWindow());

    int x1 = x - 2;
    int x2 = x + 182 + 2;

    renderNumber(context, minecraft.font, String.valueOf(currentExperience), x1, y, true);
    renderNumber(context, minecraft.font, String.valueOf(experienceNeeded), x2, y, false);
  }

  private static void renderNumber(
      GuiGraphicsExtractor context,
      Font textRenderer,
      String number,
      int x,
      int y,
      boolean rightAligned
  ) {
    int renderX = x + (rightAligned ? -textRenderer.width(number) : 0);
    int renderY = y + Math.round((5 - textRenderer.lineHeight + 2) / 2f);

    context.text(textRenderer, number, renderX + 1, renderY, CommonColors.BLACK, false);
    context.text(textRenderer, number, renderX - 1, renderY, CommonColors.BLACK, false);
    context.text(textRenderer, number, renderX, renderY + 1, CommonColors.BLACK, false);
    context.text(textRenderer, number, renderX, renderY - 1, CommonColors.BLACK, false);
    context.text(textRenderer, number, renderX, renderY, CommonColors.WHITE, false);
  }
}
