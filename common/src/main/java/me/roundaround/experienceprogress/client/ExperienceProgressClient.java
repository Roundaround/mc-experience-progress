package me.roundaround.experienceprogress.client;

import com.mojang.blaze3d.platform.InputConstants;
import me.roundaround.experienceprogress.generated.Constants;
import me.roundaround.trove.client.KeyBindings;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.gui.components.debug.DebugEntryNoop;
import net.minecraft.client.gui.components.debug.DebugScreenEntry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;

import java.util.function.BiConsumer;

public final class ExperienceProgressClient {
  public static final ResourceKey<DebugScreenEntry> DEBUG_HUD_ENTRY = ResourceKey.create(
      ClientRegistries.DEBUG_SCREEN_ENTRY,
      Identifier.fromNamespaceAndPath(Constants.MOD_ID, "visibility")
  );

  public static KeyMapping toggleKeyBinding;

  private ExperienceProgressClient() {}

  public static void registerDebugEntries(BiConsumer<ResourceKey<DebugScreenEntry>, DebugScreenEntry> registrar) {
    registrar.accept(DEBUG_HUD_ENTRY, new DebugEntryNoop());
  }

  public static void initClient() {
    toggleKeyBinding = KeyBindings.register(new KeyMapping(
        "experienceprogress.keybind.toggle",
        InputConstants.Type.KEYBOARD,
        InputConstants.KEY_X,
        KeyMapping.Category.DEBUG
    ));
  }
}
