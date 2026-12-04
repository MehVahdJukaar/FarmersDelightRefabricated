package vectorwing.farmersdelight.common.mixin;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.core.BlockPos;
import net.minecraft.core.dispenser.BlockSource;
import net.minecraft.core.dispenser.DispenseBehavior;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.DispenserBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.block.entity.dispenser.CuttingBoardDispenseBehavior;
import vectorwing.farmersdelight.common.registry.ModBlocks;

@Mixin(DispenserBlock.class)
public abstract class CuttingBoardDispenserMixin
{

	@Inject(
			method = "dispenseFrom",
			at = @At(
					value = "INVOKE",
					target = "Lnet/minecraft/world/level/block/DispenserBlock;getDispenseMethods(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/item/ItemStack;)Ljava/util/List;"
			),
			cancellable = true
	)
	public void onCuttingBoardDispenseFromInject(ServerLevel level, BlockState state, BlockPos pos, CallbackInfo ci, @Local(name = "blockEntity") DispenserBlockEntity blockEntity, @Local(name = "slot") int slot, @Local(name = "source") BlockSource source, @Local(name = "itemStack") ItemStack stack) {
		BlockState facingState = level.getBlockState(pos.relative(state.getValue(DispenserBlock.FACING)));
		if (Configuration.ENABLE_DISPENSER_TOOLS_CUTTING_BOARD.get() && facingState.is(ModBlocks.CUTTING_BOARD.get())) {
			DispenseBehavior.DispenseResult execute = CuttingBoardDispenseBehavior.INSTANCE.execute(source, stack);
			if (execute.shouldStop())
				ci.cancel();
		}
	}
}
