import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ReversorString
 * Testa a inversão de strings em diferentes cenários
 */
class ReversorStringTest {

    // Instância do reversor que será testado
    private final ReversorString reversor = new ReversorString();

    /**
     * Testa inversão de palavra simples
     */
    @Test
    void testPalavraSimples() {
        // "ola" invertido deve ser "alo"
        assertEquals("alo", reversor.inverter("ola"), 
            "'ola' invertido deveria ser 'alo'");
    }

    /**
     * Testa inversão de frase com espaços
     */
    @Test
    void testFrase() {
        // "ab cde" invertido deve ser "edc ba"
        assertEquals("edc ba", reversor.inverter("ab cde"), 
            "'ab cde' invertido deveria ser 'edc ba'");
    }

    /**
     * Testa inversão de string vazia
     */
    @Test
    void testStringVazia() {
        // String vazia invertida deve continuar vazia
        assertEquals("", reversor.inverter(""), 
            "String vazia invertida deveria continuar vazia");
    }

    /**
     * Testa comportamento com string nula
     */
    @Test
    void testStringNula() {
        // String nula deve retornar null
        assertNull(reversor.inverter(null), 
            "String nula deveria retornar null");
    }
}
