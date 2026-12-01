package io.ncbpfluffybear.fluffymachines.items;

import static org.junit.jupiter.api.Assertions.assertTrue;

import io.github.thebusybiscuit.slimefun4.core.attributes.NotHopperable;
import io.ncbpfluffybear.fluffymachines.machines.WarpPad;
import io.ncbpfluffybear.fluffymachines.multiblocks.components.SuperheatedFurnace;
import org.junit.jupiter.api.Test;

class BarrelHopperTest {

    // Sus materiales (BARREL, SMOKER, COMPOSTER, BLAST_FURNACE) tienen inventario vanilla:
    // sin NotHopperable las tolvas vacian items en ese contenedor oculto y se pierden.
    @Test
    void containerBackedBlocksRejectHoppers() {
        assertTrue(NotHopperable.class.isAssignableFrom(Barrel.class));
        assertTrue(NotHopperable.class.isAssignableFrom(MiniBarrel.class));
        assertTrue(NotHopperable.class.isAssignableFrom(WarpPad.class));
        assertTrue(NotHopperable.class.isAssignableFrom(SuperheatedFurnace.class));
    }
}
