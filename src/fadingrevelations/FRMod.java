package fadingrevelations;

import fadingrevelations.content.FREffects;
import fadingrevelations.content.FRItems;
import fadingrevelations.content.FRLiquids;
import fadingrevelations.content.FRUnitTypes;
import fadingrevelations.content.FRWeapons;
import fadingrevelations.content.units.FRMissiles;
import mindustry.mod.Mod;

public class FRMod extends Mod {
    public void loadContent(){
        FREffects.load();
        FRWeapons.load();
        FRMissiles.load();
        FRItems.load();
        FRLiquids.load();
        FRUnitTypes.load();
    }
}
