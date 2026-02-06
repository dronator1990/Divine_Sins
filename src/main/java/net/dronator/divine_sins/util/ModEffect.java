package net.dronator.divine_sins.util;

import net.dronator.divine_sins.DivineSins;
import net.dronator.divine_sins.util.mob_effects.LifeStealEffect;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static net.dronator.divine_sins.DivineSins.MODID;

public class ModEffect {

    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, MODID);

    public static final DeferredHolder<MobEffect, LifeStealEffect> LIFE_STEAL =
            MOB_EFFECTS.register("life_steal", LifeStealEffect::new);

    public static void register(IEventBus eventBus) {
        MOB_EFFECTS.register(eventBus);
    }
}
