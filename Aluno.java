package ao.universidade.poo.biblioteca;

import java.util.ArrayList;
import java.util.List;

public class Aluno {
    private String nome;
    private String numeroMatricula;
    private String curso;
    private List<Livro> emprestimos = new ArrayList<>();

    public Aluno(String nome, String numeroMatricula, String curso) {
        setNome(nome);
        setNumeroMatricula(numeroMatricula);
        setCurso(curso);
    }

    public String getNome() { return nome; }
    public void setNome(String nome) {
        if (nome == null || nome.isBlank())
            throw new IllegalArgumentException("Nome inválido!");
        this.nome = nome;
    }

    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) {
        if (numeroMatricula == null || numeroMatricula.isBlank())
            throw new IllegalArgumentException("Número de matrícula inválido!");
        this.numeroMatricula = numeroMatricula;
    }

    public String getCurso() { return curso; }
    public void setCurso(String curso) {
        this.curso = (curso == null) ? "" : curso;
    }

    public List<Livro> getEmprestimos() {
        return new ArrayList<>(emprestimos);
    }

    public boolean matricularLivro(Livro livro) {
        if (livro == null)
            throw new IllegalArgumentException("Livro não pode ser vazio!");

        if (!livro.emprestar()) {
            System.out.println("\n❌ ERRO: Livro indisponível para empréstimo!");
            return false;
        }
        emprestimos.add(livro);
        System.out.println("\n✅ Empréstimo realizado com SUCESSO!");
        return true;
    }

    public boolean devolverLivro(Livro livro) {
        if (livro == null)
            throw new IllegalArgumentException("Livro não pode ser vazio!");
        boolean removido = emprestimos.remove(livro);
        if (removido) livro.devolver();
        return removido;
    }

    public String mostrarEmprestimos() {
        if (emprestimos.isEmpty())
            return "\n📚 " + nome + " não tem livros emprestados.";
        StringBuilder sb = new StringBuilder("\n📚 Empréstimos de " + nome + ":\n");
        for (Livro l : emprestimos) sb.append("   ➜ ").append(l.info()).append("\n");
        return sb.toString();
    }

    @Override public String toString() {
        return nome + " | Matrícula: " + numeroMatricula + " | Curso: " + curso;
    }
}
