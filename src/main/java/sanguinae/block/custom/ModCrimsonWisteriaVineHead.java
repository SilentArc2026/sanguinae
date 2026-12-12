package sanguinae.block.custom;

import com.mojang.serialization.MapCodec;
import net.minecraft.block.AbstractPlantStemBlock;
import net.minecraft.block.Block;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.WorldView;
import sanguinae.block.ModBlocks;

import static net.minecraft.block.CaveVines.SHAPE;

public class ModCrimsonWisteriaVineHead extends AbstractPlantStemBlock {

    public ModCrimsonWisteriaVineHead(Settings settings) {
        super(settings, Direction.DOWN, SHAPE, false, 0.1D);
    }

    @Override
    protected MapCodec<? extends AbstractPlantStemBlock> getCodec() {
        return null;
    }

    @Override
    protected int getGrowthLength(Random random) {
        return 1;
    }

    @Override
    protected boolean chooseStemState(BlockState state) {
        return state.isAir();
    }

    @Override
    protected Block getPlant() {
        return ModBlocks.CRIMSON_WISTERIA_VINE_BODY;
    }

    // FIX: This is the internal method Mojang uses to see what the block can hang from!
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
}
