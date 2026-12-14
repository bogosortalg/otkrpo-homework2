package app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DiscriminantSolverTest {
    @Test
    void twoRoots() {
        double[] roots = DiscriminantSolver.solve(1, -5, 6);
        assertArrayEquals(new double[]{2.0, 3.0}, roots, 1e-9);
    }
    @Test
    void oneRoot() {
        double[] roots = DiscriminantSolver.solve(1, -4, 4);
        assertArrayEquals(new double[]{2.0}, roots, 1e-9);
    }
    @Test
    void noRoots() {
        assertEquals(0, DiscriminantSolver.solve(1, 0, 1).length);
    }
}
