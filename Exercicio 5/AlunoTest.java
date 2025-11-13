import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para Aluno
 * Testa a validação de aprovação do aluno
 */
class AlunoTest {

    /**
     * Testa aluno aprovado com nota acima da média
     */
    @Test
    void testAlunoAprovado() {
        // Cria aluno com nota 7.0
        Aluno aluno = new Aluno("João", 7.0);
        // Verifica se está aprovado
        assertTrue(aluno.isAprovado(), "Aluno com nota 7.0 deveria estar aprovado");
    }

    /**
     * Testa aluno reprovado com nota abaixo da média
     */
    @Test
    void testAlunoReprovado() {
        // Cria aluno com nota 5.9
        Aluno aluno = new Aluno("Maria", 5.9);
        // Verifica se está reprovado
        assertFalse(aluno.isAprovado(), "Aluno com nota 5.9 deveria estar reprovado");
    }

    /**
     * Testa aluno aprovado exatamente na média (6.0)
     */
    @Test
    void testAlunoAprovadoNaMedia() {
        // Cria aluno com nota 6.0 (média mínima)
        Aluno aluno = new Aluno("Carlos", 6.0);
        // Verifica se está aprovado
        assertTrue(aluno.isAprovado(), "Aluno com nota 6.0 (média) deveria estar aprovado");
    }
}
