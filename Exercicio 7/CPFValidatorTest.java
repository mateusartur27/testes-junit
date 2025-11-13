import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para CPFValidator
 * Testa a validação do formato de CPF
 */
class CPFValidatorTest {

    // Instância do validador que será testado
    private final CPFValidator validator = new CPFValidator();

    /**
     * Testa CPF com formato válido (XXX.XXX.XXX-XX)
     */
    @Test
    void testCPFValido() {
        // Testa CPF no formato correto
        assertTrue(validator.validar("123.456.789-00"), 
            "CPF 123.456.789-00 deveria ser válido");
    }

    /**
     * Testa CPFs com formatos inválidos
     */
    @Test
    void testCPFInvalido() {
        // Testa CPF sem pontuação
        assertFalse(validator.validar("12345678900"), 
            "CPF sem pontuação deveria ser inválido");
        // Testa CPF com dígito verificador incompleto
        assertFalse(validator.validar("123.456.789-0"), 
            "CPF com dígito incompleto deveria ser inválido");
        // Testa CPF com letras
        assertFalse(validator.validar("abc.def.ghi-jk"), 
            "CPF com letras deveria ser inválido");
        // Testa CPF nulo
        assertFalse(validator.validar(null), 
            "CPF nulo deveria ser inválido");
    }
}
