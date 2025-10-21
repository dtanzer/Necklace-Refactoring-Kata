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
            handleNext(item, storage);
        }
    }

    private void handleNext(Necklace item, JewelleryStorage storage) {
        secondHandler.handle(item, storage);
    }

    protected boolean appliesTo(Necklace item) {
        return item.stone == Jewel.Diamond;
    }

    protected void pack(Necklace item, JewelleryStorage storage) {
        storage.safe.add(item);
    }
}
