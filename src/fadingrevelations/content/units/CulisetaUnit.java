package fadingrevelations.content.units;

import arc.audio.Sound;
import fadingrevelations.content.FREffects;
import mindustry.content.UnitTypes;
import mindustry.entities.abilities.SpawnDeathAbility;
import mindustry.entities.bullet.BasicBulletType;
import mindustry.entities.bullet.BulletType;
import mindustry.entities.effect.ParticleEffect;
import mindustry.gen.PayloadUnit;
import mindustry.type.UnitType;
import mindustry.type.Weapon;

public class CulisetaUnit {
    public static UnitType culiseta;

    public static void load(){
        
        culiseta = new UnitType("culiseta"){{
            constructor = PayloadUnit::create;
            localizedName = "[orange]Culiseta";
            description = "Equipped with fragging bombs, targetable missiles, railguns, and more. Manufactures assault and siege units on board to deploy upon destruction. Rotor deals damage to nearby targets.";
            flying = true;
            engineSize = 0;
            lowAltitude = true;
            health = 16500;
            armor = 3;
            range = 270;
            speed = 1;
            hitSize = 64;
            strafePenalty = 1;
            weapons.add(new Weapon(){{
                x = 0; y = 0;
                shootX = 0;
                shootY = 0;
                mirror = false;
                //shootSound =
                rotate = false;
                alwaysShooting = true;
                ignoreRotation = true;
                shootCone = 360;
                reload = 15;
                recoil = 0;
                bullet = new BulletType() {{
                    status = FREffects.powerfulDownraft;
                    statusDuration = 20;
                    instantDisappear = true;
                    splashDamage = 15;
                    splashDamageRadius = 88;
                    pierceBuilding = true;
                    knockback = 0.4f;
                    shootEffect = new ParticleEffect(){{
                       region = "fadingrevelations-culiseta-rotor";
                       particles = 1;
                       followParent = true;
                       rotWithParent = true;
                       lifetime = 20;
                       length = 0;
                       sizeFrom = 120;
                       sizeTo = 120;
                       spin = 16;
                       layer = 95.1f; 
                    }};
                }};
            }});

            weapons.add(new Weapon(){{
                x = 0; y = 0;
                reload = 180;
                mirror = false;
                //shootSound =
                bullet = new BasicBulletType(3f, 425f){{
                    width = 32f; height = 32f;
                    sprite = "large-orb";
                    lightning = 4;
                    lightningDamage = 20f;
                    //hitEffect = 
                }};
            }});

            abilities.add(new SpawnDeathAbility(UnitTypes.dagger, 8, 45f));

        }};
    }
}
