/**
 * Classe que representa um aluno com nome e nota
 */
public class Aluno {

    // Atributo que armazena o nome do aluno
    private String nome;
    
    // Atributo que armazena a nota do aluno
    private double nota;

    /**
     * Construtor que inicializa um aluno com nome e nota
     * @param nome - nome do aluno
     * @param nota - nota do aluno
     */
    public Aluno(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }

    /**
     * Retorna o nome do aluno
     * @return nome do aluno
     */
    public String getNome() {
        return nome;
    }

    /**
     * Verifica se o aluno foi aprovado
     * @return true se a nota for maior ou igual a 6.0, false caso contrário
     */
    public boolean isAprovado() {
        return nota >= 6.0;
    }
}
