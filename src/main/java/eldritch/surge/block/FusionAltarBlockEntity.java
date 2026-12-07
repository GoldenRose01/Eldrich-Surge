package eldritch.surge.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public class FusionAltarBlockEntity extends BlockEntity {
    public FusionAltarBlockEntity(BlockPos pos, BlockState state) {
        super(EldritchBlocks.FUSION_ALTAR_BLOCK_ENTITY, pos, state);
    }
}
