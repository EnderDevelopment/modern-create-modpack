package com.example.trainpackkit;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Surveyor tool: right-click a block to read its position, coordinates and distance
 * from the last surveyed point. Useful for planning straight Create track sections
 * and modern road segments in creative mode.
 */
public class SurveyorToolItem extends Item {

    public SurveyorToolItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        BlockPos pos = context.getClickedPos();
        BlockState state = level.getBlockState(pos);
        if (!level.isClientSide()) {
            String line = "Surveyed " + state.getBlock().getName().getString()
                    + " at [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]";
            var lastOpt = player.getPersistentData().getLong("TrainpackKitLastSurvey");
            if (player.getPersistentData().contains("TrainpackKitLastSurvey")) {
                BlockPos lastPos = BlockPos.of(lastOpt.orElse(0L));
                double dist = Math.sqrt(pos.distSqr(lastPos));
                line += String.format(" | distance from last: %.1f blocks", dist);
            }
            player.getPersistentData().putLong("TrainpackKitLastSurvey", pos.asLong());
            player.sendSystemMessage(Component.literal(line));
        }
        player.swing(context.getHand(), SwingAnimation.DEFAULT, true);
        return InteractionResult.SUCCESS;
    }
}
