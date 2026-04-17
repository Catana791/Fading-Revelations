package  fadingrevelations.content;

import arc.audio.Sound;
import arc.graphics.*;
import arc.math.Interp;
import fadingrevelations.content.units.CulisetaUnit;

import static mindustry.Vars.*;
import mindustry.entities.bullet.ExplosionBulletType;
import mindustry.entities.bullet.FlakBulletType;
import mindustry.entities.effect.MultiEffect;
import mindustry.entities.effect.ParticleEffect;
import mindustry.entities.effect.WaveEffect;
import mindustry.gen.Sounds;
import mindustry.gen.*;
import mindustry.maps.filters.MirrorFilter;
import mindustry.type.UnitType;
import mindustry.type.Weapon;
import mindustry.type.unit.MissileUnitType;

public class FRUnitTypes {
    public static UnitType
        nukeMissle,
        phaseMissle,
        plastMissle,
        surgeMissle,
        tinyMissle,
        tinyMissle2,
        tinyMissle3,
        tinyMissle4;

        public static void load(){
            CulisetaUnit.load();
            nukeMissle = new MissileUnitType("nuke-missle"){{
                flying = true;
                speed = 7;
                lifetime = 320;
                trailColor = Color.valueOf("9cb664");
                trailLength = 25;
                deathSound = Sounds.none;
                weapons.add(new Weapon(){{
                    shootCone = 360f;
                    mirror = false;
                    reload = 1;
                    shootOnDeath = true;
                    shake = 20;
                    bullet = new ExplosionBulletType(5000f, 240f){{
                        buildingDamageMultiplier = 0.05f;
                        suppressionRange = 240;
                        suppressionDuration = 360;
                        hitShake = 12;
                        reflectable = false;
                        //hitSound = tree.getSound();
                        hitSoundVolume = 6f;

                        status = FREffects.radiated;

                        hitEffect = new MultiEffect(
                            new WaveEffect(){{
                                sizeFrom = 0;
                                sizeTo = 250;
                                lifetime = 120;
                                colorFrom = Color.valueOf("edf3a9");
                                colorTo = Color.valueOf("9cb664");
                                startDelay = 20;
                            }},

                            new ParticleEffect(){{
                                baseLength = 120;
                                lifetime = 120;
                                colorFrom = Color.valueOf("edf3a9");
                                colorTo = Color.valueOf("fefefe");
                                interp = Interp.circleOut;
                                cone = 360;
                                particles = 32;
                                sizeFrom = 12;
                                sizeTo = 0;
                                spin = 0.2f;
                            }}
                        );
                    }};
                }});
            }};

            phaseMissle = new MissileUnitType("phase-missle"){{
                flying = true;
                speed = 6.8f;
                lifetime = 240;
                //deathExplosionEffect = 
                trailColor = Color.valueOf("f19583");
                trailLength = 22;
                weapons.add(new Weapon(){{
                    shootCone = 360;
                    mirror = false;
                    reload = 1;
                    shootOnDeath = true;
                    shake = 9;
                    bullet = new ExplosionBulletType(2200f, 70){{
                        hitColor = Color.valueOf("f19583");
                        collidesAir = true;
                        collidesGround = false;
                        buildingDamageMultiplier = 0;
                        fragLifeMin = 0.1f;
                        fragBullets = 7;
                        fragBullet = new FlakBulletType(){{
                            speed = 3.4f;
                            damage = 100f;
                            collidesAir = true;
                            collidesGround = false;
                            collidesTiles = false;
                            buildingDamageMultiplier = 0;
                            drag = 0.02f;
                            //hitEffect = 
                            //despawnEffect = 
                            knockback = 0.8f;
                            lifetime = 23;
                            height = 18;
                            width = 9;
                            splashDamageRadius = 40;
                            splashDamage = 80;
                            backColor = Color.valueOf("f19583");
                            trailColor = Color.valueOf("f19583");
                            hitColor = Color.valueOf("f19583");
                            frontColor = Color.valueOf("ffffff");
                            //smokeEffect = 
                            despawnShake = 6;
                            lightRadius = 30;
                            lightOpacity = 0.5f;
                            lightColor = Color.valueOf("f19583");
                            trailLength = 20;
                            trailWidth = 3.5f;
                            //trailEffect = 
                        }};
                    }};
                }});
            }};
        }
}
