package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;

public abstract class PackingResponsibilityHandler {
    public void handle(Necklace item, JewelleryStorage storage) {
        if (appliesTo(item)) {
            pack(item, storage);
        } else {
            handleNext(item, storage);
        }
    }

    protected abstract boolean appliesTo(Necklace item);
    protected abstract void pack(Necklace item, JewelleryStorage storage);
    protected abstract void handleNext(Necklace item, JewelleryStorage storage);
}
