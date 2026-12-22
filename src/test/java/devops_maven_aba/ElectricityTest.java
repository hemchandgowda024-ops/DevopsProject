
package devops_maven_aba;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class ElectricityTest {

    @Test
    public void testZeroUnits() {
        assertEquals(50.0, Electricity.calculateBill(0));
    }

    @Test
    public void testFirstSlab() {
        assertEquals(250.0, Electricity.calculateBill(100));
    }

    @Test
    public void testSecondSlab() {
        assertEquals(400.0, Electricity.calculateBill(150));
    }

    @Test
    public void testThirdSlab() {
        assertEquals(800.0, Electricity.calculateBill(250));
    }
    
    @Test
    public void testExactly200Units() {
        assertEquals(550.0, Electricity.calculateBill(200));
    }

    @Test
    public void testExactly300Units() {
        assertEquals(1050.0, Electricity.calculateBill(300));
    }

    @Test
    public void testAbove300Units() {
        assertEquals(1400.0, Electricity.calculateBill(350));
    }

    @Test
    public void testNegativeUnits() {
        assertThrows(IllegalArgumentException.class,
                () -> Electricity.calculateBill(-10));
    }
}
