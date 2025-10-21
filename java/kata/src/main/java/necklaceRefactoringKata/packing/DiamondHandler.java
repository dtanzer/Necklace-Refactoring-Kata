package necklaceRefactoringKata.packing;

import necklaceRefactoringKata.JewelleryStorage;
import necklaceRefactoringKata.jewellery.Jewel;
import necklaceRefactoringKata.jewellery.Necklace;

public class DiamondHandler extends PackingResponsibilityHandler {

    public DiamondHandler(PackingResponsibilityHandler next) {
        super(next);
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
