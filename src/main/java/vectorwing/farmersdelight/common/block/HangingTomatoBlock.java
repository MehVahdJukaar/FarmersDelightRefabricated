package vectorwing.farmersdelight.common.block;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import org.jspecify.annotations.Nullable;
import vectorwing.farmersdelight.common.Configuration;
import vectorwing.farmersdelight.common.registry.ModBlocks;
import vectorwing.farmersdelight.refabricated.block.ISpecialRemoval;

public class HangingTomatoBlock extends TomatoBlock implements ISpecialRemoval
{
	public HangingTomatoBlock(Properties properties) {
		super(properties, false);
		registerDefaultState(stateDefinition.any().setValue(getAgeProperty(), 0));
	}

	@Override
	public void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
		if (!state.canSurvive(level, pos)) {
			placeRope(level, pos);
		}
	}

	// Kinda the patches took from Neo (ServerPlayerGameMode#removeBlock, IBlockStateExtension#onDestroyedByPlayer and HangingTomatoBlock#onDestroyedByPlayer)
	public static boolean beforeBlockBreak(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity) {
		Block block = state.getBlock();
		if (block instanceof HangingTomatoBlock && Configuration.ENABLE_TOMATO_ROPE_PERMANENCE.get()) {
			BlockState adjustedState = block.playerWillDestroy(level, pos, state, player);

			if (player.preventsBlockDrops()) {
				placeRope(level, pos);
				block.destroy(level, pos, state);
				return true;
			} else {
				ItemStack held = player.getMainHandItem();
				ItemStack copy = held.copy();
				held.mineBlock(level, adjustedState, pos, player);
				if (player.hasCorrectToolForDrops(adjustedState)) {
					placeRope(level, pos);
					block.destroy(level, pos, state);
					block.playerDestroy(level, player, pos, adjustedState, blockEntity, copy);
				}

				return false;
			}
		}
		return true;
	}

	// It's here to prevent the "flicker" that appears before the replacement is synced to client, which does not and cannot happen on the client.
	public static void afterClientBlockBreak(Level level, Player player, BlockPos pos, BlockState state) {
		Block block = state.getBlock();
		if (block instanceof HangingTomatoBlock tomato && Configuration.ENABLE_TOMATO_ROPE_PERMANENCE.get()) {
			tomato.playerWillDestroy(level, pos, state, player);
			HangingTomatoBlock.placeRope(level, pos);
		}
	}

	@Override
	public void onRemove(BlockState state, Level level, BlockPos pos, BlockState newState, boolean movedByPiston) {
		if (Configuration.ENABLE_TOMATO_ROPE_PERMANENCE.get() && !movedByPiston && !state.is(newState.getBlock()))
			placeRope(level, pos);
	}

	public static boolean placeRope(LevelAccessor level, BlockPos pos) {
		Block configuredRopeBlock = BuiltInRegistries.BLOCK.getValue(Identifier.parse(Configuration.DEFAULT_TOMATO_VINE_ROPE.get()));
		if (configuredRopeBlock == null) {
			configuredRopeBlock = ModBlocks.ROPE.get();
		}
		BlockState finalRopeState = configuredRopeBlock.equals(ModBlocks.ROPE.get())
			? RopeBlock.getStateWithConnections(ModBlocks.ROPE.get().defaultBlockState(), level, pos, Direction.UP)
			: configuredRopeBlock.defaultBlockState();

		return level.setBlock(pos, finalRopeState, level.isClientSide() ? 11 : 3);
	}

	@Override
	protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
		builder.add(VINE_AGE);
	}
}
