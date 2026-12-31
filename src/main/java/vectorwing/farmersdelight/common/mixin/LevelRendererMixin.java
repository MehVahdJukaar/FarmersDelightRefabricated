package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.WeatherEffectRenderer;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import vectorwing.farmersdelight.common.block.AbstractStoveBlock;

@Mixin(ClientLevel.class)
public abstract class LevelRendererMixin
{
	@ModifyExpressionValue(
		method = "tickWeatherEffects",
		at = @At(
			value = "INVOKE",
			target = "Lnet/minecraft/world/level/block/CampfireBlock;isLitCampfire(Lnet/minecraft/world/level/block/state/BlockState;)Z"))
	private boolean fd$addSmokeToLitCampfire(boolean original, @Local BlockState state) {
		return original || AbstractStoveBlock.isLitStove(state);
	}
}
