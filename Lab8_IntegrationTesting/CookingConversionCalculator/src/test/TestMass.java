package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sqa.main.MassConverter;

public class TestMass {

    private MassConverter converter;

    @BeforeEach
    void setUp() {
        converter = new MassConverter();
    }

    @Test
    void testCupToGram() {
        double result = converter.convert(1, "cup", "gram");
        assertEquals(125.0, result, 0.001, "1 cup should be 125 grams");
    }

    @Test
    void testTablespoonToGram() {
        double result = converter.convert(2, "tablespoon", "gram");
        assertEquals(16.0, result, 0.001, "2 tablespoons should be 16 grams");
    }

    @Test
    void testTeaspoonToGram() {
        double result = converter.convert(3, "teaspoon", "gram");
        assertEquals(9.0, result, 0.001, "3 teaspoons should be 9 grams");
    }

    @Test
    void testOzToGram() {
        double result = converter.convert(2, "oz", "gram");
        assertEquals(56, result, 0.001, "2 oz should be 56.698 grams");
    }

    @Test
    void testPoundToKilogram() {
        double result = converter.convert(5, "pound", "kilogram");
        assertEquals(2, result, 0.001, "5 pounds should be 2.27 kilograms");
    }
}
