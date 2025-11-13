import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para a classe Calculadora
 * Testa as operações de soma, subtração, multiplicação e divisão
 */
class CalculadoraTest {

    // Instância da calculadora que será testada
    private final Calculadora calculadora = new Calculadora();

    /**
     * Testa o método somar com diferentes valores
     */
    @Test
    void testSomar() {
        // Testa soma de números positivos
        assertEquals(5, calculadora.somar(2, 3), "2 + 3 deveria resultar em 5");
        // Testa soma com número negativo
        assertEquals(-1, calculadora.somar(2, -3), "2 + (-3) deveria resultar em -1");
        // Testa soma de zeros
        assertEquals(0, calculadora.somar(0, 0), "0 + 0 deveria resultar em 0");
    }

    /**
     * Testa o método subtrair com diferentes valores
     */
    @Test
    void testSubtrair() {
        // Testa subtração onde o resultado é negativo
        assertEquals(-1, calculadora.subtrair(2, 3), "2 - 3 deveria resultar em -1");
        // Testa subtração com número negativo
        assertEquals(5, calculadora.subtrair(2, -3), "2 - (-3) deveria resultar em 5");
        // Testa subtração de zeros
        assertEquals(0, calculadora.subtrair(0, 0), "0 - 0 deveria resultar em 0");
    }

    /**
     * Testa o método multiplicar com diferentes valores
     */
    @Test
    void testMultiplicar() {
        // Testa multiplicação de números positivos
        assertEquals(6, calculadora.multiplicar(2, 3), "2 * 3 deveria resultar em 6");
        // Testa multiplicação com número negativo
        assertEquals(-6, calculadora.multiplicar(2, -3), "2 * (-3) deveria resultar em -6");
        // Testa multiplicação por zero
        assertEquals(0, calculadora.multiplicar(0, 5), "0 * 5 deveria resultar em 0");
    }

    /**
     * Testa o método dividir com diferentes valores e exceções
     */
    @Test
    void testDividir() {
        // Testa divisão normal
        assertEquals(2.0, calculadora.dividir(6, 3), "6 / 3 deveria resultar em 2.0");
        // Testa divisão com número negativo
        assertEquals(-2.0, calculadora.dividir(6, -3), "6 / (-3) deveria resultar em -2.0");
        // Testa se lança exceção ao dividir por zero
        assertThrows(IllegalArgumentException.class, () -> {
            calculadora.dividir(1, 0);
        }, "Dividir por zero deveria lançar IllegalArgumentException");
    }
}
