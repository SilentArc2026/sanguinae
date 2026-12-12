package sanguinae.world.tree;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import net.minecraft.block.BlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.random.Random;
import net.minecraft.world.gen.treedecorator.TreeDecorator;
import net.minecraft.world.gen.treedecorator.TreeDecoratorType;
import sanguinae.block.ModBlocks;

public class CrimsonWisteriaTreeDecorator extends TreeDecorator {
    public static final MapCodec<CrimsonWisteriaTreeDecorator> CODEC = Codec.floatRange(0.0F, 1.0F)
            .fieldOf("probability")
            .xmap(CrimsonWisteriaTreeDecorator::new, decorator -> decorator.probability);

    private final float probability;

    public CrimsonWisteriaTreeDecorator(float probability) {
        this.probability = probability;
    }

    @Override
    protected TreeDecoratorType<?> getType() {
        return ModTreeDecorators.WISTERIA_VINES;
    }

    @Override
    public void generate(TreeDecorator.Generator generator) {
        Random random = generator.getRandom();

        generator.getLeavesPositions().forEach(pos -> {
            if (random.nextFloat() < this.probability) {
                BlockPos belowPos = pos.down();
                if (generator.isAir(belowPos)) {
                    this.generateVineColumn(belowPos, generator, random);
                }
            }
        });
    }

    private void generateVineColumn(BlockPos startPos, TreeDecorator.Generator generator, Random random) {
        int length = 1 + random.nextInt(3); // Random length: 1 to 3 blocks
        BlockPos.Mutable mutablePos = startPos.mutableCopy();

        for (int i = 0; i < length; i++) {
            if (generator.isAir(mutablePos)) {
                BlockState state = (i == length - 1)
                        ? ModBlocks.CRIMSON_WISTERIA_VINE_HEAD.getDefaultState()
                        : ModBlocks.CRIMSON_WISTERIA_VINE_BODY.getDefaultState();

                generator.replace(mutablePos, state);
                mutablePos.move(Direction.DOWN);
            } else {
                if (i > 0) {
                    mutablePos.move(Direction.UP);
                    generator.replace(mutablePos, ModBlocks.CRIMSON_WISTERIA_VINE_HEAD.getDefaultState());
                }
                break;
            }
        }
    }
}