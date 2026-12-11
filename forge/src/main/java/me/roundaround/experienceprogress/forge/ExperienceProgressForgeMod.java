package me.roundaround.experienceprogress.forge;

import me.roundaround.experienceprogress.client.ExperienceProgressClient;
import me.roundaround.trove.forge.TroveForge;
import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLEnvironment;
import net.minecraftforge.registries.RegisterEvent;

@Mod("experienceprogress")
public final class ExperienceProgressForgeMod {
  public ExperienceProgressForgeMod(FMLJavaModLoadingContext context) {
    TroveForge.bootstrap(context);

    // ClientRegistries doesn't exist on the dedicated server.
    if (FMLEnvironment.dist.isClient()) {
      RegisterEvent.getBus(context.getModBusGroup()).addListener(event -> event.register(
          ClientRegistries.DEBUG_SCREEN_ENTRY,
          helper -> ExperienceProgressClient.registerDebugEntries(helper::register)
      ));
      ExperienceProgressForgeClient.init();
    }

    FMLClientSetupEvent.getBus(context.getModBusGroup())
        .addListener(event -> ExperienceProgressClient.initClient());
  }
}
