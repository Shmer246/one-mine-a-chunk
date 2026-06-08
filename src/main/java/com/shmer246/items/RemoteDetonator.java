package com.shmer246.items;

import com.shmer246.DataComponentRegistry;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class RemoteDetonator extends Item {
    public RemoteDetonator(Properties properties) {
        super(properties.stacksTo(1));
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack =player.getItemInHand(hand);
        if (player.isShiftKeyDown())
            return InteractionResult.PASS;
        BlockPos pos=stack.get(DataComponentRegistry.DETONATION_POS);
        if(pos==null) return InteractionResult.PASS;
        level.explode(player,pos.getX(),pos.getY(),pos.getZ(),200,true,Level.ExplosionInteraction.MOB);
        stack.set(DataComponentRegistry.DETONATION_POS,null);
        return InteractionResult.SUCCESS;
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        ItemStack stack =context.getItemInHand();
        Player player = context.getPlayer();
        if(player.isShiftKeyDown())
            stack.set(DataComponentRegistry.DETONATION_POS,context.getClickedPos());
        else{
            return InteractionResult.PASS;
        }
        return InteractionResult.SUCCESS;
    }
}

