package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;
import necklaceRefactoringKata.jewellery.PendantNecklace;

public class SecondHandler {
    void handle(Necklace item, JewelleryStorage storage) {
        if(appliesTo(item)) {
            pack(item, storage);
        } else {
            handleNext(item, storage);
        }
    }

    protected boolean appliesTo(Necklace item) {
        return !item.isHeavy();
    }
    protected void pack(Necklace item, JewelleryStorage storage) {
        storage.box.topShelf.add(item);
    }
    protected void handleNext(Necklace item, JewelleryStorage storage) {
        handleHeavyItems(item, storage);
    }

    private static void handleHeavyItems(Necklace item, JewelleryStorage storage) {
        if (item instanceof PendantNecklace pendantNecklace) {
            storage.tree.add(pendantNecklace.chain);
            storage.box.topShelf.add(pendantNecklace.pendant);
        } else {
            storage.tree.add(item);
        }
    }
}
