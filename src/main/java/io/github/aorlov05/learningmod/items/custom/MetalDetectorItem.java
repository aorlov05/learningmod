package io.github.aorlov05.learningmod.items.custom;

import io.github.aorlov05.learningmod.LearningMod;
import io.github.aorlov05.learningmod.blocks.ModBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public class MetalDetectorItem extends Item {

    public MetalDetectorItem(Properties properties) {
        super(properties);
    }

    // Called when player clicks on a block
    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos clickedPos = context.getClickedPos();
        Player player = context.getPlayer();
        if (!level.isClientSide()) {
            boolean foundBlock = false;
            for (int i = 0; i <= clickedPos.getY() + 64; i++) {
                BlockPos testPos = clickedPos.below(i);
                BlockState testBlock = level.getBlockState(testPos);
                if (testBlock.is(Blocks.IRON_ORE) || testBlock.is(Blocks.DIAMOND_ORE)
                        || testBlock.is(ModBlocks.SAPPHIRE_ORE)) {
                    context.getItemInHand().hurtAndBreak(1, player, context.getHand());
                    level.playSound(null, clickedPos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS);
                    // TODO Replace position with translatable key (ie %x, %y, %z)
                    player.sendSystemMessage(Component.literal("Found ")
                            .append(testBlock.getBlock().getName())
                            .append(" at location ")
                            .append(Component.literal(testPos.getX() + "," + testPos.getY() + "," + testPos.getZ())));
                    foundBlock = true;
                    break;
                }
            }

            if (!foundBlock) {
                player.sendSystemMessage(Component.translatable("item." + LearningMod.MODID + ".metal_detector.no_valuables"));
            }
        }

        return InteractionResult.SUCCESS;
    }
}
