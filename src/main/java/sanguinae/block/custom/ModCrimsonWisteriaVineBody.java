package sanguinae.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractPlantBlock;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.world.WorldView;
import sanguinae.block.ModBlocks;

import static net.minecraft.block.CaveVines.SHAPE;

public class ModCrimsonWisteriaVineBody extends AbstractPlantBlock {
    public ModCrimsonWisteriaVineBody(Settings settings) {
        super(settings, Direction.DOWN, SHAPE, false);
    }

    @Override
    protected AbstractPlantStemBlock getStem() {
        return (AbstractPlantStemBlock) ModBlocks.CRIMSON_WISTERIA_VINE_HEAD;
    }

    @Override
    protected boolean canAttachTo(BlockState state) {
        return state.isOf(ModBlocks.CRIMSON_WISTERIA_LEAVES) ||
        state.isOf(ModBlocks.CRIMSON_WISTERIA_VINE_BODY) ||
        state.isOf(ModBlocks.CRIMSON_WISTERIA_VINE_HEAD);
    }
    @Override
    public boolean canPlaceAt(BlockState state, WorldView world, BlockPos pos) {
        BlockPos attachedPos = pos.up();
        BlockState attachedState = world.getBlockState(attachedPos);
        return this.canAttachTo(attachedState);
    }

    @Override
    protected MapCodec<? extends AbstractPlantBlock> getCodec() {
        return null;
    }
}