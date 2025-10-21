package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;
import necklaceRefactoringKata.jewellery.PendantNecklace;

public class ThirdHandler extends PackingResponsibilityHandler {

    @Override
    protected boolean appliesTo(Necklace item) {
        return item instanceof PendantNecklace;
    }

    @Override
    protected void pack(Necklace item, JewelleryStorage storage) {
        PendantNecklace pendantNecklace = (PendantNecklace) item;
        storage.tree.add(pendantNecklace.chain);
        storage.box.topShelf.add(pendantNecklace.pendant);
    }

    @Override
    protected void handleNext(Necklace item, JewelleryStorage storage) {
        handleEveryOtherItem(item, storage);
    }

    private boolean handleEveryOtherItem(Necklace item, JewelleryStorage storage) {
        return storage.tree.add(item);
    }

}
