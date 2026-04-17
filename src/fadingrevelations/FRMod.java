package fadingrevelations;

import fadingrevelations.content.FRItems;
import mindustry.mod.Mod;

public class FRMod extends Mod {
    public void loadContent(){
        FRItems.load();
    }
}