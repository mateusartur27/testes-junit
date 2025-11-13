import java.util.regex.Pattern;

/**
 * Classe que valida endereços de e-mail usando expressões regulares (Regex)
 */
public class ValidadorEmail {

    // Expressão regular que define o formato válido de um e-mail
    // Formato: nome@dominio.extensao
    private static final String EMAIL_REGEX =
            "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
            "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";

    // Pattern compilado a partir da regex para melhor performance
    private static final Pattern pattern = Pattern.compile(EMAIL_REGEX);

    /**
     * Verifica se um endereço de e-mail é válido
     * @param email - endereço de e-mail a ser validado
     * @return true se o e-mail é válido, false caso contrário
     */
    public boolean isEmailValido(String email) {
        // Retorna falso se o e-mail for nulo
        if (email == null) {
            return false;
        }
        // Verifica se o e-mail corresponde ao padrão da regex
        return pattern.matcher(email).matches();
    }
}
