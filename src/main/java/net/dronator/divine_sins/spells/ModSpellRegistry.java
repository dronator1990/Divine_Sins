package net.dronator.divine_sins.spells;

import io.redspace.ironsspellbooks.api.registry.SpellRegistry;
import net.dronator.divine_sins.DivineSins;
import net.dronator.divine_sins.spells.holy.*;
import net.dronator.divine_sins.spells.blood.*;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;
import io.redspace.ironsspellbooks.api.spells.AbstractSpell;

import java.util.function.Supplier;

public class ModSpellRegistry {
    public static final DeferredRegister<AbstractSpell> SPELLS = DeferredRegister.create(SpellRegistry.SPELL_REGISTRY_KEY, DivineSins.MODID);

    private static Supplier<AbstractSpell> registerSpell(AbstractSpell spell) {
        return SPELLS.register(spell.getSpellName(), () -> spell);
    }

    //public static final Supplier<AbstractSpell> ENVY_SPELL = registerSpell(new EnvySpell());
    public static final Supplier<AbstractSpell> GLUTTONY_SPELL = registerSpell(new GluttonySpell());
    public static final Supplier<AbstractSpell> GREED_SPELL = registerSpell(new GreedSpell());
    /*
    public static final Supplier<AbstractSpell> LUST_SPELL = registerSpell(new LustSpell());
    public static final Supplier<AbstractSpell> PRIDE_SPELL = registerSpell(new PrideSpell());
    public static final Supplier<AbstractSpell> SLOTH_SPELL = registerSpell(new SlothSpell());
    */
    public static final Supplier<AbstractSpell> WRATH_SPELL = registerSpell(new WrathSpell());

    /*
    public static final Supplier<AbstractSpell> CHARITY_SPELL = registerSpell(new CharitySpell());
    public static final Supplier<AbstractSpell> CHASTITY_SPELL = registerSpell(new ChastitySpell());
    */
    public static final Supplier<AbstractSpell> DILIGENCE_SPELL = registerSpell(new DiligenceSpell());
    /*
    public static final Supplier<AbstractSpell> HUMILITY_SPELL = registerSpell(new HumilitySpell());
    public static final Supplier<AbstractSpell> KINDNESS_SPELL = registerSpell(new KindnessSpell());
    */
    public static final Supplier<AbstractSpell> PATIENCE_SPELL = registerSpell(new PatienceSpell());
    //public static final Supplier<AbstractSpell> TEMPERANCE_SPELL = registerSpell(new TemperanceSpell());


    public static void register(IEventBus eventBus) {
        SPELLS.register(eventBus);
    }

}
