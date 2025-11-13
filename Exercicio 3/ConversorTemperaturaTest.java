import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ConversorTemperatura
 * Testa as conversões entre Celsius e Fahrenheit
 */
class ConversorTemperaturaTest {

    // Instância do conversor que será testado
    private final ConversorTemperatura conversor = new ConversorTemperatura();

    /**
     * Testa a conversão de Celsius para Fahrenheit
     */
    @Test
    void testCelsiusParaFahrenheit() {
        // Testa ponto de congelamento da água (0°C = 32°F)
        assertEquals(32, conversor.celsiusParaFahrenheit(0), "0°C deveria ser 32°F");
        // Testa ponto de ebulição da água (100°C = 212°F)
        assertEquals(212, conversor.celsiusParaFahrenheit(100), "100°C deveria ser 212°F");
        // Testa temperatura negativa (-20°C = -4°F)
        assertEquals(-4, conversor.celsiusParaFahrenheit(-20), "-20°C deveria ser -4°F");
    }

    /**
     * Testa a conversão de Fahrenheit para Celsius
     */
    @Test
    void testFahrenheitParaCelsius() {
        // Testa ponto de congelamento da água (32°F = 0°C)
        assertEquals(0, conversor.fahrenheitParaCelsius(32), "32°F deveria ser 0°C");
        // Testa ponto de ebulição da água (212°F = 100°C)
        assertEquals(100, conversor.fahrenheitParaCelsius(212), "212°F deveria ser 100°C");
        // Testa temperatura negativa (-4°F = -20°C)
        assertEquals(-20, conversor.fahrenheitParaCelsius(-4), 0.001, "-4°F deveria ser -20°C");
    }
}
