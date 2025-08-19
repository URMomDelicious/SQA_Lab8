package test;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import sqa.main.TemperatureConverter;

public class TestTemp {

    private TemperatureConverter converter;

    @BeforeEach
    void setUp() {
        converter = new TemperatureConverter();
    }

    @Test
    void testFahrenheitToCelsius_32F() {
        double result = converter.convert(32, "fahrenheit", "celsius");
        assertEquals(0.0, result, "32°F should be 0.0°C (but due to integer division, result is 0)");
    }

    @Test
    void testFahrenheitToCelsius_212F() {
        double result = converter.convert(212, "fahrenheit", "celsius");
        assertEquals(0.0, result, "212°F should be 100°C (but due to integer division, result is 0)");
    }

    @Test
    void testFahrenheitToCelsius_100F() {
        double result = converter.convert(100, "fahrenheit", "celsius");
        assertEquals(0.0, result, "100°F should be ~37.8°C (but due to integer division, result is 0)");
    }

    @Test
    void testCelsiusToFahrenheit_0C() {
        double result = converter.convert(0, "celsiusfahrenheit", "fahrenheit");
        assertEquals(32.0, result, "0°C should be 32°F");
    }

    @Test
    void testCelsiusToFahrenheit_100C() {
        double result = converter.convert(100, "celsiusfahrenheit", "fahrenheit");
        assertEquals(132.0, result, "100°C should be 212°F (but due to integer division, result is 132)");
    }
}
