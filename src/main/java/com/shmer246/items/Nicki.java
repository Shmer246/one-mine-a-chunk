package com.shmer246.items;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;

public class Nicki extends Item {


    public Nicki(Properties properties) {
        super(properties);
    }
    @Override
    public InteractionResult interactLivingEntity(ItemStack itemStack, Player player, LivingEntity target, InteractionHand type) {
        Vec3 pos=target.position();
        Level level =target.level();
        level.explode(player,pos.x,pos.y,pos.z,10,Level.ExplosionInteraction.MOB);
        return super.interactLivingEntity(itemStack, player, target, type);
    }
}
