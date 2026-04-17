package fadingrevelations;

import fadingrevelations.content.FREffects;
import fadingrevelations.content.FRItems;
import fadingrevelations.content.FRLiquids;
import fadingrevelations.content.FRUnitTypes;
import mindustry.mod.Mod;

public class FRMod extends Mod {
    public void loadContent(){
        FRItems.load();
        FREffects.load();
        FRLiquids.load();
        FRUnitTypes.load();
    }
}