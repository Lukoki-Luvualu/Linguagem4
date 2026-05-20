package ao.universidade.poo.biblioteca;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BibliotecaApp {
    // Listas para guardar dados cadastrados
    private static List<Livro> listaLivros = new ArrayList<>();
    private static List<Aluno> listaAlunos = new ArrayList<>();
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=============================================");
        System.out.println("📚 SISTEMA DE BIBLIOTECA - MENU INTERATIVO");
        System.out.println("=============================================");

        int opcao;
        do {
            System.out.println("\n===== ESCOLHA UMA OPÇÃO =====");
            System.out.println("1 - Cadastrar LIVRO");
            System.out.println("2 - Cadastrar ALUNO");
            System.out.println("3 - Fazer PEDIDO DE EMPRÉSTIMO");
            System.out.println("4 - Ver TODOS os livros");
            System.out.println("5 - Ver empréstimos de um aluno");
            System.out.println("0 - SAIR do sistema");
            System.out.print("Digite a opção: ");

            while (!input.hasNextInt()) {
                System.out.print("❌ Digite um número válido: ");
                input.next();
            }
            opcao = input.nextInt();
            input.nextLine(); // limpa buffer

            switch (opcao) {
                case 1: cadastrarLivro(); break;
                case 2: cadastrarAluno(); break;
                case 3: fazerEmprestimo(); break;
                case 4: listarLivros(); break;
                case 5: verEmprestimosAluno(); break;
                case 0: System.out.println("\n👋 Sistema encerrado! Até breve."); break;
                default: System.out.println("\n⚠️ Opção inválida! Tente novamente.");
            }
        } while (opcao != 0);
        input.close();
    }

    // Cadastrar Livro
    private static void cadastrarLivro() {
        System.out.println("\n--- CADASTRAR LIVRO ---");
        try {
            System.out.print("Título: ");
            String titulo = input.nextLine();
            System.out.print("Autor: ");
            String autor = input.nextLine();
            System.out.print("ISBN (13 dígitos): ");
            String isbn = input.nextLine();

            Livro novoLivro = new Livro(titulo, autor, isbn);
            listaLivros.add(novoLivro);
            System.out.println("\n✅ Livro cadastrado com sucesso!");
            System.out.println(novoLivro.info());
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Erro: " + e.getMessage());
        }
    }

    // Cadastrar Aluno
    private static void cadastrarAluno() {
        System.out.println("\n--- CADASTRAR ALUNO ---");
        try {
            System.out.print("Nome completo: ");
            String nome = input.nextLine();
            System.out.print("Número da matrícula: ");
            String matricula = input.nextLine();
            System.out.print("Curso: ");
            String curso = input.nextLine();

            Aluno novoAluno = new Aluno(nome, matricula, curso);
            listaAlunos.add(novoAluno);
            System.out.println("\n✅ Aluno cadastrado com sucesso!");
            System.out.println(novoAluno);
        } catch (IllegalArgumentException e) {
            System.out.println("\n❌ Erro: " + e.getMessage());
        }
    }

    // Somente Fazer Empréstimo (VERIFICA DISPONIBILIDADE)
    private static void fazerEmprestimo() {
        if (listaLivros.isEmpty() || listaAlunos.isEmpty()) {
            System.out.println("\n⚠️ Cadastre pelo menos 1 livro e 1 aluno primeiro!");
            return;
        }
        System.out.println("\n--- PEDIDO DE EMPRÉSTIMO ---");
        try {
            System.out.print("Digite a MATRÍCULA do aluno: ");
            String matricula = input.nextLine();
            Aluno alunoEncontrado = null;
            for (Aluno a : listaAlunos) {
                if (a.getNumeroMatricula().equalsIgnoreCase(matricula)) {
                    alunoEncontrado = a;
                    break;
                }
            }
            if (alunoEncontrado == null) {
                System.out.println("\n❌ Aluno não encontrado!");
                return;
            }

            System.out.print("Digite o ISBN do livro: ");
            String isbn = input.nextLine();
            Livro livroEncontrado = null;
            for (Livro l : listaLivros) {
                if (l.getIsbn().equals(isbn)) {
                    livroEncontrado = l;
                    break;
                }
            }
            if (livroEncontrado == null) {
                System.out.println("\n❌ Livro não encontrado!");
                return;
            }

            // Apartir daqui podemos fazer a verificação automática de disponibilidade
            System.out.println("\n🔍 Verificando disponibilidade...");
            System.out.println(livroEncontrado.info());
            alunoEncontrado.matricularLivro(livroEncontrado);

        } catch (Exception e) {
            System.out.println("\n❌ Erro: " + e.getMessage());
        }
    }

    // Listar todos os livros
    private static void listarLivros() {
        if (listaLivros.isEmpty()) {
            System.out.println("\n📭 Nenhum livro cadastrado.");
            return;
        }
        System.out.println("\n--- LISTA DE TODOS OS LIVROS ---");
        for (int i = 0; i < listaLivros.size(); i++) {
            System.out.println((i+1) + ". " + listaLivros.get(i).info());
        }
    }

    // Ver empréstimos do aluno
    private static void verEmprestimosAluno() {
        if (listaAlunos.isEmpty()) {
            System.out.println("\n📭 Nenhum aluno cadastrado.");
            return;
        }
        System.out.print("\nDigite a MATRÍCULA do aluno: ");
        String matricula = input.nextLine();
        for (Aluno a : listaAlunos) {
            if (a.getNumeroMatricula().equalsIgnoreCase(matricula)) {
                System.out.println(a.mostrarEmprestimos());
                return;
            }
        }
        System.out.println("\n❌ Aluno não encontrado!");
    }
}