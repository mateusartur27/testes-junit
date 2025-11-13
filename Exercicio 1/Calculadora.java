/**
 * Classe que implementa operações matemáticas básicas
 */
public class Calculadora {

    /**
     * Soma dois números inteiros
     * @param a - primeiro número
     * @param b - segundo número
     * @return resultado da soma de a + b
     */
    public int somar(int a, int b) {
        return a + b;
    }

    /**
     * Subtrai dois números inteiros
     * @param a - primeiro número
     * @param b - segundo número
     * @return resultado da subtração de a - b
     */
    public int subtrair(int a, int b) {
        return a - b;
    }

    /**
     * Multiplica dois números inteiros
     * @param a - primeiro número
     * @param b - segundo número
     * @return resultado da multiplicação de a * b
     */
    public int multiplicar(int a, int b) {
        return a * b;
    }

    /**
     * Divide dois números inteiros
     * @param a - numerador
     * @param b - denominador
     * @return resultado da divisão de a / b
     * @throws IllegalArgumentException se o denominador for zero
     */
    public double dividir(int a, int b) {
        // Verifica se o denominador é zero para evitar erro de divisão
        if (b == 0) {
            throw new IllegalArgumentException("Não pode dividir por zero");
        }
        return (double) a / b;
    }
}
