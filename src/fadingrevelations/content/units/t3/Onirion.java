package fadingrevelations.content.units.t3;

import mindustry.gen.PayloadUnit;
import mindustry.type.UnitType;
import mindustry.type.Weapon;



public class Onirion {
    
    public static UnitType onirion;

    public static void load(){
        onirion = new UnitType("onirion"){{
            constructor = PayloadUnit::create;
            localizedName = "Onirion";
            description = "Equipped with a torpedo cannon, dual missile launchers, and swerving machine guns. Additionally, drops bombs on targets underneath it. Rotors deal large damage to nearby targets.";
            payloadCapacity = 64;
            flying = true;
            engineSize = 0;
            lowAltitude = true;
            health = 5400;
            armor = 6;
            hitSize = 23;
            range = 240;
            speed = 1;
            strafePenalty = 1;
            weapons.add(new Weapon(){{
                x = 0; y = 0;
                shootX = 0; 
                shootY = 0;
                mirror = false;
                //shootSound =
                rotate = false;
                alwaysShooting =  true;
                ignoreRotation = true;
                shootCone = 360;
                reload = 15;
            }});
        }};
    }

}
