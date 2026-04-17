package fadingrevelations.content;

import arc.graphics.Color;
import mindustry.content.Fx;
import mindustry.content.StatusEffects;
import mindustry.entities.effect.ParticleEffect;
import mindustry.type.StatusEffect;
import arc.math.Interp;

public class FREffects {

    public static StatusEffect
        efficiencyDrop,
        acidicBurn,
        emp,
        hastened,
        highEnergyBurn,
        japonicaWeakened,
        mediumDownraft,
        minimalDownraft,
        neutronFrozen,
        polymorphousBuilding,
        powerfulDownraft,
        radiated,
        shockslowed,
        slightDownraft,
        superHastened;

        public static void load() {

            efficiencyDrop = new StatusEffect("efficiency-drop"){{
                localizedName = "Efficiency Drop";
                buildSpeedMultiplier = 0.8f;
                speedMultiplier = 0.8f;
            }};

            acidicBurn = new StatusEffect("acidic-burn"){{
                localizedName = "Acidic Burn";
                speedMultiplier = 0.8f;
                damageMultiplier = 0.8f;
                effect = Fx.none;
            }};

            emp = new StatusEffect("emp"){{
                localizedName = "Emp";
                speedMultiplier = 0.4f;
                damageMultiplier = 0.6f;
                healthMultiplier = 0.8f;
                reloadMultiplier = 0.7f;
            }};

            hastened = new StatusEffect("hastened"){{
                localizedName = "Hastened";
                reloadMultiplier = 1.6f;
                alwaysUnlocked = true;
            }};

            highEnergyBurn = new StatusEffect("high-energy-burn"){{
                localizedName = "High Energy Burn";
                alwaysUnlocked = true;
                damage = 0.4f;
                reloadMultiplier = 0.85f;
                color = Color.valueOf("e8d174");
                applyColor = Color.valueOf("e8d174");
                affinities.add(StatusEffects.wet);
                opposites.add(StatusEffects.tarred);
                effect = new ParticleEffect() {{
                    particles = 8;
                    sizeFrom = 1;
                    sizeTo = 2.7f;
                    colorFrom = Color.valueOf("e8d174");
                    colorTo = Color.valueOf("fffab8");
                    line = true;
                    strokeFrom = 0.6f;
                    strokeTo = 1;
                    interp = Interp.pow10Out;
                    sizeInterp = Interp.pow10Out;
                }};
            }};

            japonicaWeakened = new StatusEffect("japonica-weakened"){{
                localizedName = "Japonica Weakened";
                buildSpeedMultiplier = 0.8f;
                damageMultiplier = 0.8f;
                reloadMultiplier = 0.8f;
                alwaysUnlocked = true;
                speedMultiplier = 0.8f;
            }};
        }
}