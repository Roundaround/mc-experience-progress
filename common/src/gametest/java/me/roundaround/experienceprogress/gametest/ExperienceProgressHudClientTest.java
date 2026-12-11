package me.roundaround.experienceprogress.gametest;

import com.mojang.blaze3d.platform.Window;
import me.roundaround.allay.api.gametest.ClientGameTest;
import me.roundaround.experienceprogress.client.ExperienceProgressClient;
import me.roundaround.trove.gametest.ClientTest;
import me.roundaround.trove.gametest.ClientTestContext;
import me.roundaround.trove.gametest.ClientWorld;
import me.roundaround.trove.gametest.GameTestAssertionException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.renderer.state.gui.GuiRenderState;

/**
 * Boots a world, gives the player some XP, then extracts the HUD and looks at the
 * text it submits. With the overlay off nothing may sit beside the XP bar; after
 * turning it on via the same debug entry the keybind toggles, a number must sit on
 * each side of it.
 */
@ClientGameTest
public class ExperienceProgressHudClientTest implements ClientTest {
  @Override
  public void runTest(ClientTestContext context) {
    // Survival, not creative: MultiPlayerGameMode.hasExperience() is false in creative,
    // which skips the contextual bar entirely and never reaches the overlay draw.
    try (ClientWorld world = context.worldBuilder().survival().stopTime(true).create()) {
      world.teleport(0.5, 65.0, 0.5);

      world.runCommand("xp add @s 30 points");
      context.waitFor((mc) -> mc.player != null && mc.player.experienceLevel > 0);

      setOverlay(context, false);
      int[] off = context.computeOnClient(ExperienceProgressHudClientTest::countTextBesideBar);
      if (off[0] != 0 || off[1] != 0) {
        throw new GameTestAssertionException("text beside the XP bar with the overlay off");
      }

      setOverlay(context, true);
      context.waitTicks(10);
      int[] on = context.computeOnClient(ExperienceProgressHudClientTest::countTextBesideBar);
      if (on[0] == 0) {
        throw new GameTestAssertionException("no progress number left of the XP bar");
      }
      if (on[1] == 0) {
        throw new GameTestAssertionException("no progress number right of the XP bar");
      }
    }
  }

  private static void setOverlay(ClientTestContext context, boolean enabled) {
    context.runOnClient((mc) -> {
      if (mc.debugEntries.isCurrentlyEnabled(ExperienceProgressClient.DEBUG_HUD_ENTRY_IDENTIFIER) != enabled) {
        mc.debugEntries.toggleStatus(ExperienceProgressClient.DEBUG_HUD_ENTRY_IDENTIFIER);
      }
    });
  }

  private static int[] countTextBesideBar(Minecraft mc) {
    // A scratch state: the frame's own GUI state is cleared as soon as it is drawn.
    GuiRenderState state = new GuiRenderState();
    mc.gui.hud.extractRenderState(new GuiGraphicsExtractor(mc, state, 0, 0), mc.getDeltaTracker());

    Window window = mc.getWindow();
    int barLeft = ContextualBar.EMPTY.left(window);
    int barRight = barLeft + ContextualBar.WIDTH;
    int barTop = ContextualBar.EMPTY.top(window);
    int barBottom = barTop + ContextualBar.HEIGHT;

    int[] counts = new int[2];
    state.forEachText((text) -> {
      ScreenRectangle bounds = text.bounds();
      if (bounds == null || bounds.bottom() <= barTop || bounds.top() >= barBottom) {
        return;
      }
      if (bounds.right() <= barLeft) {
        counts[0]++;
      } else if (bounds.left() >= barRight) {
        counts[1]++;
      }
    });
    return counts;
  }
}
