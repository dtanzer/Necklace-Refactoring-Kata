package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;

public abstract class PackingResponsibilityHandler {
    protected final PackingResponsibilityHandler next;

    public PackingResponsibilityHandler(PackingResponsibilityHandler next) {
        this.next = next;
    }

    public void handle(Necklace item, JewelleryStorage storage) {
        if (appliesTo(item)) {
            pack(item, storage);
        } else {
            handleNext(item, storage);
        }
    }

    protected abstract boolean appliesTo(Necklace item);
    protected abstract void pack(Necklace item, JewelleryStorage storage);
    protected void handleNext(Necklace item, JewelleryStorage storage) {
        next.handle(item, storage);
    };
}
