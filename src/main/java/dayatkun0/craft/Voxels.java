package dayatkun0.craft;

import net.minecraft.util.shape.VoxelShape;
import net.minecraft.util.shape.VoxelShapes;

public class Voxels {
    public class LIGHTNING_BLOCK {
        public static final VoxelShape NORTH = VoxelShapes.union(
                VoxelShapes.cuboid(0, 0, 0.875, 0.125, 0.875, 1),
                VoxelShapes.cuboid(0, 0, 0, 0.125, 0.875, 0.125),
                VoxelShapes.cuboid(0.875, 0, 0.875, 1, 0.875, 1),
                VoxelShapes.cuboid(0.875, 1, 0, 1, 2, 0.125),
                VoxelShapes.cuboid(0, 1, 0, 0.125, 2, 0.125),
                VoxelShapes.cuboid(0.875, 0, 0, 1, 0.875, 0.125),
                VoxelShapes.cuboid(0, 0.875, 0, 1, 1, 1),
                VoxelShapes.cuboid(0, 1.5625, 0.125, 1, 2, 0.25)
        );
        public static final VoxelShape SOUTH = VoxelShapes.union(
                VoxelShapes.cuboid(0, 0, 0.875, 0.125, 0.875, 1),
                VoxelShapes.cuboid(0, 0, 0, 0.125, 0.875, 0.125),
                VoxelShapes.cuboid(0.875, 0, 0.875, 1, 0.875, 1),
                VoxelShapes.cuboid(0, 1, 0.875, 0.125, 2, 1),
                VoxelShapes.cuboid(0.875, 1, 0.875, 1, 2, 1),
                VoxelShapes.cuboid(0.875, 0, 0, 1, 0.875, 0.125),
                VoxelShapes.cuboid(0, 0.875, 0, 1, 1, 1),
                VoxelShapes.cuboid(0, 1.5625, 0.75, 1, 2, 0.875)
        );
        public static final VoxelShape EAST = VoxelShapes.union(
                VoxelShapes.cuboid(0, 0, 0.875, 0.125, 0.875, 1),
                VoxelShapes.cuboid(0, 0, 0, 0.125, 0.875, 0.125),
                VoxelShapes.cuboid(0.875, 0, 0.875, 1, 0.875, 1),
                VoxelShapes.cuboid(0.875, 1, 0.875, 1, 2, 1),
                VoxelShapes.cuboid(0.875, 1, 0, 1, 2, 0.125),
                VoxelShapes.cuboid(0.875, 0, 0, 1, 0.875, 0.125),
                VoxelShapes.cuboid(0, 0.875, 0, 1, 1, 1),
                VoxelShapes.cuboid(0.75, 1.5625, 0, 0.875, 2, 1)
        );
        public static final VoxelShape WEST = VoxelShapes.union(
                VoxelShapes.cuboid(0, 0, 0.875, 0.125, 0.875, 1),
                VoxelShapes.cuboid(0, 0, 0, 0.125, 0.875, 0.125),
                VoxelShapes.cuboid(0.875, 0, 0.875, 1, 0.875, 1),
                VoxelShapes.cuboid(0, 1, 0, 0.125, 2, 0.125),
                VoxelShapes.cuboid(0, 1, 0.875, 0.125, 2, 1),
                VoxelShapes.cuboid(0.875, 0, 0, 1, 0.875, 0.125),
                VoxelShapes.cuboid(0, 0.875, 0, 1, 1, 1),
                VoxelShapes.cuboid(0.125, 1.5625, 0, 0.25, 2, 1)
        );
    }
}
