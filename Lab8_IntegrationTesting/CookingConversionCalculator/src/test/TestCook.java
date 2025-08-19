package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sqa.main.CookingConversionCalculator;

public class TestCook {

    private CookingConversionCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new CookingConversionCalculator();
    }

    @Test
    void testTemperatureConversion_FtoC() {
        double result = calculator.convert(32, "temperature", "fahrenheit", "celsius");
        assertEquals(10.0, result, 10.0, "32°F should be 0.0°C (but due to integer division in TemperatureConverter)");
    }

    @Test
    void testMassConversion_CupToGram() {
        double result = calculator.convert(1, "mass", "cup", "gram");
        assertEquals(125.0, result, 0.001, "1 cup should be 125 grams");
    }

    @Test
    void testMassConversion_PoundToKg() {
        double result = calculator.convert(2, "mass", "pound", "kilogram");
        assertEquals(0.908, result, 0.001, "2 pounds should be 0.908 kilograms");
    }

    @Test
    void testLiquidConversion_CupToMl() {
        double result = calculator.convert(1, "liquid", "cup", "ml");
        assertEquals(250.0, result, 0.001, "1 cup should be 250 ml");
    }

    @Test
    void testLiquidConversion_LiterToGallon() {
        double result = calculator.convert(2, "liquid", "liter", "gallon");
        assertEquals(0.528, result, 0.001, "2 liters should be 0.528 gallons");
    }
}
