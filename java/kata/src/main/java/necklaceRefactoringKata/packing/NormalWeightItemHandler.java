package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;

public class NormalWeightItemHandler extends PackingResponsibilityHandler {
    private final ThirdHandler next;

    public NormalWeightItemHandler(ThirdHandler next) {
        this.next = next;
    }

    @Override
    protected boolean appliesTo(Necklace item) {
        return !item.isHeavy();
    }
    @Override
    protected void pack(Necklace item, JewelleryStorage storage) {
        storage.box.topShelf.add(item);
    }
    @Override
    protected void handleNext(Necklace item, JewelleryStorage storage) {
        next.handle(item, storage);
    }

}
