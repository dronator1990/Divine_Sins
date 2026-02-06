package net.dronator.divine_sins.util.events;

import net.dronator.divine_sins.util.ModEffect;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.entity.living.LivingDamageEvent;

import static net.dronator.divine_sins.DivineSins.MODID;

@EventBusSubscriber(modid = MODID)
public class LifeStealEventHandler {

    @SubscribeEvent
    public static void onLivingDamage(LivingDamageEvent.Post event) {
        if (event.getSource().getEntity() instanceof LivingEntity attacker) {

            if (attacker.hasEffect(ModEffect.LIFE_STEAL)) {
                int amplifier = attacker.getEffect(ModEffect.LIFE_STEAL).getAmplifier();

                float healAmount = event.getNewDamage() * (25.0F + (amplifier * 0.25F));

                float currentHealth = attacker.getHealth();
                float maxHealth = attacker.getMaxHealth();

                if (currentHealth < maxHealth) {
                    attacker.heal(healAmount);
                }
            }
        }
    }
}