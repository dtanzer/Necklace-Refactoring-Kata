package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Jewel;
import necklaceRefactoringKata.jewellery.Necklace;

public class FirstHandler extends PackingResponsibilityHandler {
    private final SecondHandler secondHandler;

    public FirstHandler(SecondHandler secondHandler) {
        this.secondHandler = secondHandler;
    }

    @Override
    protected void handleNext(Necklace item, JewelleryStorage storage) {
        secondHandler.handle(item, storage);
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
