package me.roundaround.experienceprogress;

import me.roundaround.allay.api.Entrypoint;
import me.roundaround.experienceprogress.client.ExperienceProgressClient;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;

@Entrypoint(Entrypoint.CLIENT)
public class ExperienceProgressMod implements ClientModInitializer {
  @Override
  public void onInitializeClient() {
    ExperienceProgressClient.registerDebugEntries((key, entry) ->
        Registry.register(BuiltInClientRegistries.DEBUG_SCREEN_ENTRY, key, entry));
    ExperienceProgressClient.initClient();
  }
}
