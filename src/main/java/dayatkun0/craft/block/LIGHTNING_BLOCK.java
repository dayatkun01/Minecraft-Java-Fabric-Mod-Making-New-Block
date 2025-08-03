package dayatkun0.craft.block;

import dayatkun0.craft.MakingNewBlock;
import dayatkun0.craft.Voxels;
import net.minecraft.block.*;
import net.minecraft.block.enums.DoubleBlockHalf;
import net.minecraft.entity.LivingEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.item.ItemPlacementContext;
import net.minecraft.item.ItemStack;
import net.minecraft.state.StateManager;
import net.minecraft.state.property.Properties;
import net.minecraft.state.property.Property;
import net.minecraft.util.BlockRotation;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;
import net.minecraft.world.BlockView;
import net.minecraft.world.World;
import net.minecraft.world.block.WireOrientation;
import org.jetbrains.annotations.Nullable;

public class LIGHTNING_BLOCK extends Block implements Waterloggable {
    public LIGHTNING_BLOCK(AbstractBlock.Settings settings) {
        super(settings);
        setDefaultState(getDefaultState()
                .with(Properties.WATERLOGGED, false)
                .with(Properties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.LOWER));
    }


    public VoxelShape getVoxel(Direction direction) {
        switch (direction.getOpposite()) {
            case Direction.NORTH -> {return Voxels.LIGHTNING_BLOCK.NORTH;}
            case Direction.SOUTH -> {return Voxels.LIGHTNING_BLOCK.SOUTH;}
            case Direction.EAST -> {return Voxels.LIGHTNING_BLOCK.EAST;}
            case Direction.WEST -> {return Voxels.LIGHTNING_BLOCK.WEST;}
        }
        return VoxelShapes.fullCube();
    }

    @Override
    protected void neighborUpdate(BlockState state, World world, BlockPos pos, Block sourceBlock, @Nullable WireOrientation wireOrientation, boolean notify) {
        if(state.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {
            if(world.getBlockState(pos.offset(Direction.DOWN)).contains(Properties.DOUBLE_BLOCK_HALF) && world.getBlockState(pos.offset(Direction.DOWN)).get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER) {}
            else {
                world.breakBlock(pos, false);
            }
        }
        else if(state.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.LOWER) {
            if(world.getBlockState(pos.offset(Direction.UP)).contains(Properties.DOUBLE_BLOCK_HALF) && world.getBlockState(pos.offset(Direction.UP)).get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {}
            else {
                world.breakBlock(pos, false);
            }
        }
    }

    @Override
    protected VoxelShape getCollisionShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        return getVoxel(state.get(Properties.HORIZONTAL_FACING)).offset(0, (state.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER ? -1 : 0), 0);
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.get(Properties.WATERLOGGED) ? Fluids.WATER.getStill(false) : super.getFluidState(state);
    }

    @Override
    protected VoxelShape getOutlineShape(BlockState state, BlockView world, BlockPos pos, ShapeContext context) {
        MakingNewBlock.Console.info(state.get(Properties.HORIZONTAL_FACING).toString());

        return getVoxel(state.get(Properties.HORIZONTAL_FACING)).offset(0, (state.get(Properties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER ? -1 : 0), 0);
    }

    @Override
    protected BlockState rotate(BlockState state, BlockRotation rotation) {
        return super.rotate(state, rotation);
    }

    @Override
    protected void appendProperties(StateManager.Builder<Block, BlockState> builder) {
        builder.add(Properties.HORIZONTAL_FACING).add(Properties.WATERLOGGED).add(Properties.DOUBLE_BLOCK_HALF);
    }

    @Override
    @Nullable
    public BlockState getPlacementState(ItemPlacementContext ctx) {
        BlockPos abovePos = ctx.getBlockPos().offset(Direction.UP);
        World world = ctx.getWorld();

        if(ctx.getBlockPos().getY() < world.getTopYInclusive() && world.getBlockState(abovePos).isReplaceable()) {
            return super.getPlacementState(ctx).with(Properties.HORIZONTAL_FACING, ctx.getHorizontalPlayerFacing().getOpposite());
        }
        else return null;
    }

    @Override
    public void onPlaced(World world, BlockPos pos, BlockState state, LivingEntity placer, ItemStack itemStack) {
        world.createExplosion(placer, pos.getX() + .5, pos.getY(), pos.getZ() + .5, 1f, World.ExplosionSourceType.BLOCK);
        world.setBlockState(pos.offset(Direction.UP), state.with(Properties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER), 3);
    }
}