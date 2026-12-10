package Supervision3;

import Supervision3.SquareRoot;

public class SquareRootTest {
    // Unsure how to set up the test stuff
    @Test
    void rejectsNegativesForA() {
        assertThrows(IllegalArgumentException.class, () -> EstimateSquareRoot(-7.0,9.0));
    }
    void rejectsNegativesForN() {
        assertThrows(IllegalArgumentException.class, () -> EstimateSquareRoot(7.0,-9.0));
    }
    void ZeroNReturnsA() {
        assertEquals(7.0, () -> EstimateSquareRoot(7.0,0.0));
    }
    void ZeroAReturnsZero() {
        assertEquals(0.0, () -> EstimateSquareRoot(0.0,5.0));
    }
    void ReturnsCorrectValueForValidArgs() {
        assertEquals(1.0, () -> EstimateSquareRoot(3.0,1.0));
    }
}
