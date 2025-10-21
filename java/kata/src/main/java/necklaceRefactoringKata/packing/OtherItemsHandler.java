package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;

public class OtherItemsHandler extends PackingResponsibilityHandler{
    public OtherItemsHandler() {
        super(null);
    }

    @Override
    protected boolean appliesTo(Necklace item) {
        return true;
    }

    @Override
    protected void pack(Necklace item, JewelleryStorage storage) {
        storage.tree.add(item);
    }

    @Override
    protected void handleNext(Necklace item, JewelleryStorage storage) {
    }
}
