package test;


import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sqa.main.LiquidVolumeConverter;

public class TestLiquid {

    private LiquidVolumeConverter converter;

    @BeforeEach
    void setUp() {
        converter = new LiquidVolumeConverter();
    }

    @Test
    void testCupToMl() {
        double result = converter.convert(1, "cup", "ml");
        assertEquals(250.0, result, 0.001, "1 cup should be 250 ml");
    }

    @Test
    void testTablespoonToMl() {
        double result = converter.convert(2, "tablespoon", "ml");
        assertEquals(30.0, result, 0.001, "2 tablespoons should be 30 ml");
    }

    @Test
    void testTeaspoonToMl() {
        double result = converter.convert(3, "teaspoon", "ml");
        assertEquals(15.0, result, 0.001, "3 teaspoons should be 15 ml");
    }

    @Test
    void testOzToMl() {
        double result = converter.convert(2, "oz", "ml");
        assertEquals(59, result, 0.001, "2 oz should be 59.148 ml");
    }

    @Test
    void testLiterToGallon() {
        double result = converter.convert(1, "liter", "gallon");
        assertEquals(0.264, result, 0.001, "1 liter should be 0.264 gallon");
    }
}
