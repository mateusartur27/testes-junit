/**
 * Classe que representa uma conta bancária simples
 * com operações de depósito, saque e consulta de saldo
 */
public class ContaBancaria {

    // Atributo que armazena o saldo atual da conta
    private double saldo;

    /**
     * Construtor que inicializa a conta com um saldo inicial
     * @param saldoInicial - valor inicial do saldo da conta
     */
    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    /**
     * Retorna o saldo atual da conta
     * @return saldo da conta
     */
    public double getSaldo() {
        return saldo;
    }

    /**
     * Deposita um valor na conta
     * @param valor - valor a ser depositado (deve ser positivo)
     */
    public void depositar(double valor) {
        // Apenas deposita se o valor for positivo
        if (valor > 0) {
            saldo += valor;
        }
    }

    /**
     * Saca um valor da conta
     * @param valor - valor a ser sacado
     * @throws IllegalArgumentException se o valor for inválido ou saldo insuficiente
     */
    public void sacar(double valor) {
        // Verifica se o valor é positivo e se há saldo suficiente
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
        } else {
            throw new IllegalArgumentException("Saldo insuficiente ou valor inválido");
        }
    }
}
