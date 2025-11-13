import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para CalculadoraIMC
 * Testa o cálculo e classificação do IMC em diferentes faixas
 */
class CalculadoraIMCTest {

    // Instância da calculadora que será testada
    private final CalculadoraIMC calculadora = new CalculadoraIMC();

    /**
     * Testa classificação "Abaixo do peso" (IMC < 18.5)
     */
    @Test
    void testAbaixoDoPeso() {
        // Pessoa com 50kg e 1.75m tem IMC ≈ 16.3 (abaixo do peso)
        assertEquals("Abaixo do peso", calculadora.calcularIMC(50, 1.75), 
            "IMC de 50kg/1.75m deveria ser 'Abaixo do peso'");
    }

    /**
     * Testa classificação "Normal" (18.5 <= IMC < 24.9)
     */
    @Test
    void testNormal() {
        // Pessoa com 70kg e 1.75m tem IMC ≈ 22.9 (normal)
        assertEquals("Normal", calculadora.calcularIMC(70, 1.75), 
            "IMC de 70kg/1.75m deveria ser 'Normal'");
    }

    /**
     * Testa classificação "Sobrepeso" (24.9 <= IMC < 29.9)
     */
    @Test
    void testSobrepeso() {
        // Pessoa com 85kg e 1.75m tem IMC ≈ 27.8 (sobrepeso)
        assertEquals("Sobrepeso", calculadora.calcularIMC(85, 1.75), 
            "IMC de 85kg/1.75m deveria ser 'Sobrepeso'");
    }

    /**
     * Testa classificação "Obesidade" (IMC >= 29.9)
     */
    @Test
    void testObesidade() {
        // Pessoa com 100kg e 1.75m tem IMC ≈ 32.7 (obesidade)
        assertEquals("Obesidade", calculadora.calcularIMC(100, 1.75), 
            "IMC de 100kg/1.75m deveria ser 'Obesidade'");
    }
}
