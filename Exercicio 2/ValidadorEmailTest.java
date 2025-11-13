import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ValidadorEmail
 * Testa a validação de e-mails válidos e inválidos
 */
class ValidadorEmailTest {

    // Instância do validador que será testado
    private final ValidadorEmail validador = new ValidadorEmail();

    /**
     * Testa e-mails com formato válido
     */
    @Test
    void testEmailsValidos() {
        // Testa e-mail simples
        assertTrue(validador.isEmailValido("teste@example.com"), "teste@example.com deveria ser válido");
        // Testa e-mail com ponto no nome e domínio composto
        assertTrue(validador.isEmailValido("teste.nome@example.co.uk"), "teste.nome@example.co.uk deveria ser válido");
        // Testa e-mail com underscore e números
        assertTrue(validador.isEmailValido("teste_123@example.com"), "teste_123@example.com deveria ser válido");
    }

    /**
     * Testa e-mails com formato inválido
     */
    @Test
    void testEmailsInvalidos() {
        // Testa e-mail sem nome de domínio
        assertFalse(validador.isEmailValido("teste@.com"), "teste@.com deveria ser inválido");
        // Testa e-mail sem extensão
        assertFalse(validador.isEmailValido("teste@example"), "teste@example deveria ser inválido");
        // Testa e-mail com pontos consecutivos
        assertFalse(validador.isEmailValido("teste@example..com"), "teste@example..com deveria ser inválido");
        // Testa e-mail sem @
        assertFalse(validador.isEmailValido("teste"), "teste deveria ser inválido");
        // Testa e-mail nulo
        assertFalse(validador.isEmailValido(null), "E-mail nulo deveria ser inválido");
    }
}
