package net.dronator.divine_sins.util.mob_effects;

import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;

public class LifeStealEffect extends MobEffect {

    public LifeStealEffect() {
        super(MobEffectCategory.BENEFICIAL, 0xFF0000); // Red color
    }

    @Override
    public boolean applyEffectTick(LivingEntity entity, int amplifier) {
        return true;
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int duration, int amplifier) {
        return false;
    }
}