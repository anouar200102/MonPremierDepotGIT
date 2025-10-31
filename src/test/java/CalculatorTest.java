import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    public void validateAddition() {
        Calculator ca = new Calculator();
        int sum = ca.add(5, 5);
        Assertions.assertEquals(10, sum, "Les valeurs sont différentes");
    }

    @Test
    public void validateSubstraction() {
        Calculator ca = new Calculator();
        int sub = ca.sub(8, 5);
        Assertions.assertEquals(3, sub, "Les valeurs sont différentes");
    }
}