package me.roundaround.experienceprogress.mixin;

import com.mojang.datafixers.util.Pair;
import me.roundaround.allay.api.MixinEnv;
import net.minecraft.client.gui.Hud;
import net.minecraft.client.gui.contextualbar.ContextualBar;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Hud.class)
@MixinEnv(MixinEnv.Env.CLIENT)
public interface HudAccessor {
  @Accessor("contextualInfoBar")
  Pair<?, ContextualBar> experienceprogress$getContextualInfoBar();
}
