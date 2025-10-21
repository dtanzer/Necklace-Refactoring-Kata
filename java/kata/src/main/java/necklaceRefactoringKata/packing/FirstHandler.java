package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Jewel;
import necklaceRefactoringKata.jewellery.Necklace;
import necklaceRefactoringKata.jewellery.PendantNecklace;

public class FirstHandler {
    public void handle(Necklace item, JewelleryStorage storage) {
        if (appliesTo(item)) {
            pack(item, storage);
        } else {
            handleNext(item, storage);
        }
    }

    private static boolean appliesTo(Necklace item) {
        return item.stone == Jewel.Diamond;
    }

    private static void pack(Necklace item, JewelleryStorage storage) {
        if (item.stone == Jewel.Diamond) {
            storage.safe.add(item);
        } else {
            handleNonDiamonds(item, storage);
        }
    }
    private void handleNext(Necklace item, JewelleryStorage storage) {
        if (item.stone == Jewel.Diamond) {
            storage.safe.add(item);
        } else {
            handleNonDiamonds(item, storage);
        }
    }

    private static void handleNonDiamonds(Necklace item, JewelleryStorage storage) {
        if (!item.isHeavy()) {
            storage.box.topShelf.add(item);
        } else if (item instanceof PendantNecklace pendantNecklace) {
            storage.tree.add(pendantNecklace.chain);
            storage.box.topShelf.add(pendantNecklace.pendant);
        } else {
            storage.tree.add(item);
        }
    }
}
