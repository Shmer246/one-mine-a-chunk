package com.shmer246.items;

import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;

public class OneChunkPick extends Item {
    public OneChunkPick(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos= context.getClickedPos();
        BlockPos origin = level.getChunkAt(pos).getPos().getWorldPosition();
        for (int x = origin.getX(); x < origin.getX()+16; x++)
            for (int y = -64; y < 321; y++)
                for (int z = origin.getZ(); z < origin.getZ()+16; z++)
                    level.destroyBlock(new BlockPos(x,y,z),false,context.getPlayer());
        return super.useOn(context);
    }
}
