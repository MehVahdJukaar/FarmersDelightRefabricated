package vectorwing.farmersdelight.common.mixin.refabricated;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.LevelChunk;
import org.spongepowered.asm.mixin.Debug;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import vectorwing.farmersdelight.refabricated.block.ISpecialRemoval;

@Debug(export = true)
@Mixin(LevelChunk.class)
public abstract class LevelChunkMixin {
	@Shadow @Final private Level level;

	@Definition(
		id = "movedByPiston",
		local = @Local(
			type = boolean.class,
			name = "movedByPiston"))
	@Expression("movedByPiston = ?")
	@Inject(method = "setBlockState", at = @At(value = "MIXINEXTRAS:EXPRESSION", shift = Shift.AFTER))
	private void fdrf$modifyUponRemoval(BlockPos pos, BlockState state, int flags,
										CallbackInfoReturnable<BlockState> cir,
										@Local(name = "oldState") BlockState oldState,
										@Local(name = "movedByPiston") boolean movedByPiston) {
		if (!this.level.isClientSide() && oldState.getBlock() instanceof ISpecialRemoval special)
			special.onRemove(oldState, level, pos, state, movedByPiston);
	}
}
