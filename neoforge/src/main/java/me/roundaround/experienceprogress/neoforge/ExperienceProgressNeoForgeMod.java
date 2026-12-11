package me.roundaround.experienceprogress.neoforge;

import me.roundaround.experienceprogress.client.ExperienceProgressClient;
import me.roundaround.trove.neoforge.TroveNeoForge;
import net.minecraft.client.core.registries.ClientRegistries;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.registries.RegisterEvent;

@Mod("experienceprogress")
public final class ExperienceProgressNeoForgeMod {
  public ExperienceProgressNeoForgeMod(IEventBus modBus, ModContainer container) {
    TroveNeoForge.bootstrap(modBus, container);

    // ClientRegistries doesn't exist on the dedicated server.
    if (FMLEnvironment.getDist() == Dist.CLIENT) {
      modBus.addListener(RegisterEvent.class, event -> event.register(
          ClientRegistries.DEBUG_SCREEN_ENTRY,
          helper -> ExperienceProgressClient.registerDebugEntries(helper::register)
      ));
    }

    modBus.addListener(FMLClientSetupEvent.class, event -> ExperienceProgressClient.initClient());
  }
}
