package necklaceRefactoringKata;


import necklaceRefactoringKata.jewellery.Jewel;
import necklaceRefactoringKata.jewellery.Necklace;
import necklaceRefactoringKata.jewellery.NecklaceType;
import necklaceRefactoringKata.jewellery.Pendant;
import necklaceRefactoringKata.jewellery.PendantNecklace;
import org.approvaltests.combinations.CombinationApprovals;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.lambda.functions.Function2;
import org.lambda.functions.Function3;

class PackNecklaceTests {

    @Test
    void packAllCombinationsOfNecklaces() {
        // alle Kombinationen sind
        // * alle Jewels
        // * alle Types
        Function2<Jewel, NecklaceType, String> call = (jewel, type) -> {
            var item = new Necklace(jewel, type);
            var storage = new JewelleryStorage();
            Packer.packNecklace(item, storage);
            return storage.toString();
        };
        CombinationApprovals.verifyAllCombinations(call,
                Jewel.values(), NecklaceType.values());
    }

    @Test
    void packAllCombinationsOfPendantNecklaces() {
        // alle Kombinationen sind
        // * alle Jewels
        // * alle Types
        // * ein Pendant mit allen Jewels
        Function3<Jewel, NecklaceType, Jewel, String> call = (jewel, type, pendentJewel) -> {
            Necklace chain = new Necklace(jewel, type);
            Pendant pendant = new Pendant(pendentJewel);
            var item = new PendantNecklace(chain, pendant);
            var storage = new JewelleryStorage();
            Packer.packNecklace(item, storage);
            return storage.toString();
        };
        CombinationApprovals.verifyAllCombinations(call,
                Jewel.values(), NecklaceType.values(), Jewel.values());
    }

    @Test
    void test_pack_pearl_necklace() {
        var item = new Necklace(Jewel.Pearl, NecklaceType.Beads);
        var storage = new JewelleryStorage();
        Packer.packNecklace(item, storage);
        // TODO: check it packed it correctly
    }

    @Disabled("new feature")
    @Test
    void test_pack_diamond_pendant_necklace() {
        var item = new PendantNecklace(new Necklace(Jewel.Plain, NecklaceType.Chain), new Pendant(Jewel.Diamond));
        var storage = new JewelleryStorage();
        Packer.packNecklace(item, storage);
        // TODO: check it packed it correctly
    }
}
