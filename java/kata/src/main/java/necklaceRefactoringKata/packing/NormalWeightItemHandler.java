package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;

public class NormalWeightItemHandler extends PackingResponsibilityHandler {
    public NormalWeightItemHandler(PackingResponsibilityHandler next) {
        super(next);
    }

    @Override
    protected boolean appliesTo(Necklace item) {
        return !item.isHeavy();
    }
    @Override
    protected void pack(Necklace item, JewelleryStorage storage) {
        storage.box.topShelf.add(item);
    }

}
