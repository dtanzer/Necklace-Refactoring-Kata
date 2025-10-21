package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Jewel;
import necklaceRefactoringKata.jewellery.Necklace;

public class DiamondHandler extends PackingResponsibilityHandler {
    private final PackingResponsibilityHandler next;

    public DiamondHandler(PackingResponsibilityHandler next) {
        this.next = next;
    }

    @Override
    protected void handleNext(Necklace item, JewelleryStorage storage) {
        next.handle(item, storage);
    }

    @Override
    protected boolean appliesTo(Necklace item) {
        return item.stone == Jewel.Diamond;
    }

    @Override
    protected void pack(Necklace item, JewelleryStorage storage) {
        storage.safe.add(item);
    }
}
