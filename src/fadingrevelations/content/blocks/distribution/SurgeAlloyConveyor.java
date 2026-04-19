package fadingrevelations.content.blocks.distribution;

public class SurgeAlloyConveyor{
    public static sAConveyor

    public static void load(){{
        sAConveyor = new Conveyor("surge-alloy-conveyor"){{
            description = "Transports items forward. Faster than a titanium conveyor.";
            details = "You hear a faint Speeeeeeedwagggoooooooon in the distance.";
            localizedName = "Surge Alloy Conveyor";
            speed = 0.2f;
            health = 350;
            displaySpeed = 22;
        }};
    }};
}
