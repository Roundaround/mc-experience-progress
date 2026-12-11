package me.roundaround.experienceprogress.mixin;

import me.roundaround.allay.api.MixinEnv;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.contextualbar.ContextualBarRenderer;
import org.apache.commons.lang3.tuple.Pair;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Gui.class)
@MixinEnv(MixinEnv.Env.CLIENT)
public interface GuiAccessor {
  @Accessor("contextualInfoBar")
  Pair<?, ContextualBarRenderer> experienceprogress$getContextualInfoBar();
}
