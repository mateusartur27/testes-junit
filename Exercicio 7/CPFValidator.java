import java.util.regex.Pattern;

/**
 * Classe que valida o formato de CPF usando expressões regulares
 * Formato esperado: XXX.XXX.XXX-XX
 */
public class CPFValidator {

    // Expressão regular que define o formato válido de CPF
    // Formato: 3 dígitos . 3 dígitos . 3 dígitos - 2 dígitos
    private static final String CPF_REGEX = "^\\d{3}\\.\\d{3}\\.\\d{3}-\\d{2}$";
    
    // Pattern compilado a partir da regex para melhor performance
    private static final Pattern pattern = Pattern.compile(CPF_REGEX);

    /**
     * Valida se uma string está no formato de CPF
     * @param cpf - string a ser validada
     * @return true se o formato é válido (XXX.XXX.XXX-XX), false caso contrário
     */
    public boolean validar(String cpf) {
        // Retorna falso se o CPF for nulo
        if (cpf == null) {
            return false;
        }
        // Verifica se o CPF corresponde ao padrão da regex
        return pattern.matcher(cpf).matches();
    }
}
