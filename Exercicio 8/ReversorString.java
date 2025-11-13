/**
 * Classe que inverte strings (texto)
 */
public class ReversorString {

    /**
     * Inverte uma string, transformando a primeira letra na última e vice-versa
     * Exemplo: "ola" vira "alo"
     * @param texto - string a ser invertida
     * @return string invertida, ou null se o texto for null
     */
    public String inverter(String texto) {
        // Retorna null se o texto for nulo
        if (texto == null) {
            return null;
        }
        // Usa StringBuilder para inverter a string de forma eficiente
        return new StringBuilder(texto).reverse().toString();
    }
}
