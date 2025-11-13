import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para LoginService
 * Testa a autenticação com credenciais válidas, inválidas e nulas
 */
class LoginServiceTest {

    // Instância do serviço de login que será testado
    private final LoginService loginService = new LoginService();

    /**
     * Testa autenticação com credenciais válidas
     */
    @Test
    void testAutenticacaoValida() {
        // Credenciais corretas: admin / 1234
        assertTrue(loginService.autenticar("admin", "1234"), 
            "Login com credenciais corretas (admin/1234) deveria ser bem-sucedido");
    }

    /**
     * Testa autenticação com credenciais inválidas
     */
    @Test
    void testAutenticacaoInvalida() {
        // Testa com senha incorreta
        assertFalse(loginService.autenticar("admin", "wrongpassword"), 
            "Login com senha incorreta deveria falhar");
        // Testa com usuário incorreto
        assertFalse(loginService.autenticar("wronguser", "1234"), 
            "Login com usuário incorreto deveria falhar");
    }

    /**
     * Testa comportamento com campos nulos
     */
    @Test
    void testCamposNulos() {
        // Testa com usuário nulo
        assertFalse(loginService.autenticar(null, "1234"), 
            "Login com usuário nulo deveria falhar");
        // Testa com senha nula
        assertFalse(loginService.autenticar("admin", null), 
            "Login com senha nula deveria falhar");
        // Testa com ambos nulos
        assertFalse(loginService.autenticar(null, null), 
            "Login com ambos campos nulos deveria falhar");
    }
}
