package fadingrevelations.content.blocks.distribution;

import mindustry.content.Items;
import mindustry.type.Category;
import mindustry.type.ItemStack;
import mindustry.world.blocks.distribution.Conveyor;
import mindustry.world.blocks.storage.StorageBlock;

public class FRDistribution{
    public static Conveyor 
        sAConveyor,
        aMConveyor,
        mAccelerator,
        sABridge,
        tinyMD,
        tBridge,
        tDistributor,
        tJunction,
        tRouter;
    public static StorageBlock
        depository;

    public static void load(){{
        sAConveyor = new Conveyor("surge-alloy-conveyor"){{
            description = "Transports items forward. Faster than a titanium conveyor.";
            details = "You hear a faint Speeeeeeedwagggoooooooon in the distance.";
            localizedName = "Surge Alloy Conveyor";
            speed = 0.2f;
            health = 350;
            displayedSpeed = 22;
        }};

        depository = new StorageBlock("depository"){{
            localizedName = "Depository";
            description = "Stores a gigantic amount of items of each type, akin to a vault. Expands storage when placed next to a core. Contents can be retrieved with an unloader.";
            size = 4;
            hasItems = true;
            itemCapacity = 4000;
            health = 760;
            coreMerge = true;
            category = Category.effect;
            requirements = ItemStack.with(
              Items.titanium, 300,
              Items.thorium, 180,
              Items.plastanium, 20
            );
        }};

        
    }};
}
