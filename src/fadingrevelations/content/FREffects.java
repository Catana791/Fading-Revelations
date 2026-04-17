package fadingrevelations.content;

import arc.graphics.Color;
import mindustry.type.StatusEffect;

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
        }
}