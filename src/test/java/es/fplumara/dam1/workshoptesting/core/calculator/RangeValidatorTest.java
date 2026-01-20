package es.fplumara.dam1.workshoptesting.core.calculator;

import es.fplumara.dam1.workshoptesting.core.validation.RangeValidator;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RangeValidatorTest {
    private static RangeValidator rangeValidator;
    @BeforeAll
    public static void setUp(){
        rangeValidator = new RangeValidator();
    }

    @ParameterizedTest
    @CsvSource({
            "50",
            "30",
            "89",
            "300",
            "-1",
            "121"
    })
    public void comprobarRangoEdad(int original){

        boolean resultado = rangeValidator.isValidAge(original);
        assertTrue(resultado);
    }
}