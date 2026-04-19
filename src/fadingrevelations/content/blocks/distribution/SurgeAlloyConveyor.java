package fadingrevelations.content.blocks.distribution;

import mindustry.world.blocks.distribution.Conveyor;

public class SurgeAlloyConveyor{
    public static Conveyor sAConveyor;

    public static void load(){{
        sAConveyor = new Conveyor("surge-alloy-conveyor"){{
            description = "Transports items forward. Faster than a titanium conveyor.";
            details = "You hear a faint Speeeeeeedwagggoooooooon in the distance.";
            localizedName = "Surge Alloy Conveyor";
            speed = 0.2f;
            health = 350;
            displayedSpeed = 22;
            
        }};
    }};
}
