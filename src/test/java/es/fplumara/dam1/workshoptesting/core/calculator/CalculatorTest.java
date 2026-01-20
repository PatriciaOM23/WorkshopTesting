package es.fplumara.dam1.workshoptesting.core.calculator;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorTest {
    private static Calculator calculator;
    @BeforeAll
    public static void setUp(){
        calculator = new Calculator();
    }


    @Test
    public void divisionEnteraPorCero(){
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class, () -> {
            calculator.divide(4,0);
        });
        assertEquals("División por cero no permitida", ex.getMessage());

    }


}
