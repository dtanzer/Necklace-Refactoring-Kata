package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Necklace;
import necklaceRefactoringKata.jewellery.PendantNecklace;

public class PendantNecklaceHandler extends PackingResponsibilityHandler {

    public PendantNecklaceHandler(PackingResponsibilityHandler next) {
        super(next);
    }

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

}
