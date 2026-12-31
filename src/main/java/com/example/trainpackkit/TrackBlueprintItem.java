package com.example.trainpackkit;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.SwingAnimation;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

/**
 * Track blueprint: right-click in the air to clear the stored first point,
 * right-click a block to store it; with two points stored, prints the Manhattan
 * and straight-line distance so you can size Create rail sections.
 */
public class TrackBlueprintItem extends Item {

    public TrackBlueprintItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Player player = context.getPlayer();
        if (player == null) {
            return InteractionResult.PASS;
        }
        var pos = context.getClickedPos();
        var data = player.getPersistentData();
        if (!data.contains("TrainpackKitPtA")) {
            data.putLong("TrainpackKitPtA", pos.asLong());
            if (!context.getLevel().isClientSide()) {
                player.sendSystemMessage(Component.literal("Blueprint point A set at ["
                        + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]."));
            }
            player.swing(context.getHand(), SwingAnimation.DEFAULT, true);
            return InteractionResult.SUCCESS;
        }
        long aLong = data.getLong("TrainpackKitPtA").orElse(0L);
        if (aLong == pos.asLong()) {
            if (!context.getLevel().isClientSide()) {
                player.sendSystemMessage(Component.literal("Blueprint cleared (same point clicked)."));
            }
            data.remove("TrainpackKitPtA");
            return InteractionResult.SUCCESS;
        }
        var a = net.minecraft.core.BlockPos.of(aLong);
        int manhattan = a.distManhattan(pos);
        double euclid = Math.sqrt(a.distSqr(pos));
        if (!context.getLevel().isClientSide()) {
            player.sendSystemMessage(Component.literal(String.format(
                    "Track section: %d blocks Manhattan (%.1f straight). "
                            + "Roughly %d rail blocks for a direct run.",
                    manhattan, euclid, (int) Math.ceil(euclid))));
        }
        data.remove("TrainpackKitPtA");
        player.swing(context.getHand(), SwingAnimation.DEFAULT, true);
        return InteractionResult.SUCCESS;
    }
}
