import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de teste para ContaBancaria
 * Testa as operações de depósito, saque e validação de saldo
 */
class ContaBancariaTest {

    /**
     * Testa a operação de depósito
     */
    @Test
    void testDepositar() {
        // Cria conta com saldo inicial de 100
        ContaBancaria conta = new ContaBancaria(100);
        // Deposita 50
        conta.depositar(50);
        // Verifica se o saldo ficou 150
        assertEquals(150, conta.getSaldo(), "Saldo após depositar 50 deveria ser 150");
    }

    /**
     * Testa a operação de saque com saldo suficiente
     */
    @Test
    void testSacar() {
        // Cria conta com saldo inicial de 100
        ContaBancaria conta = new ContaBancaria(100);
        // Saca 50
        conta.sacar(50);
        // Verifica se o saldo ficou 50
        assertEquals(50, conta.getSaldo(), "Saldo após sacar 50 deveria ser 50");
    }

    /**
     * Testa se lança exceção ao tentar sacar com saldo insuficiente
     */
    @Test
    void testSacarSaldoInsuficiente() {
        // Cria conta com saldo inicial de 100
        ContaBancaria conta = new ContaBancaria(100);
        // Verifica se lança exceção ao tentar sacar 150
        assertThrows(IllegalArgumentException.class, () -> {
            conta.sacar(150);
        }, "Sacar mais que o saldo deveria lançar exceção");
    }
}
