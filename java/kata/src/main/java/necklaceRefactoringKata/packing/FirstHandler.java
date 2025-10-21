package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Jewel;
import necklaceRefactoringKata.jewellery.Necklace;

public class FirstHandler {
    private final SecondHandler secondHandler;

    public FirstHandler(SecondHandler secondHandler) {
        this.secondHandler = secondHandler;
    }

    public void handle(Necklace item, JewelleryStorage storage) {
        if (appliesTo(item)) {
            pack(item, storage);
        } else {
            secondHandler.handleNext(item, storage);
        }
    }

    private static boolean appliesTo(Necklace item) {
        return item.stone == Jewel.Diamond;
    }

    private static void pack(Necklace item, JewelleryStorage storage) {
        storage.safe.add(item);
    }
}
