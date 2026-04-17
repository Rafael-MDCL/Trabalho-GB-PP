public class Main {
    public static void main(String[] args) {

        // Cadastro de livros - Rafael
        Livro livro1 = new Livro("Introdução à POO", "João Silva", "978-0-13-468599-1");
        Livro livro2 = new Livro("Estruturas de Dados", "Maria Costa", "978-0-13-110362-7");

        System.out.println("=== Livros Cadastrados ===");
        livro1.exibirInformacoes();
        System.out.println();
        livro2.exibirInformacoes();

        // Cadastro de usuários - Rafael
        Aluno aluno = new Aluno("João Silva", "A001", "Ciência da Computação");
        Professor professor = new Professor("Ana Maria", "P001", "Engenharia de Software");

        System.out.println("\n=== Usuários Cadastrados ===");
        aluno.exibirTipoUsuario();
        System.out.println();
        professor.exibirTipoUsuario();

        // Empréstimo de livro para o aluno - Grasieli
        System.out.println("\n=== Empréstimo ===");
        livro1.emprestar();
        Emprestimo emp1 = new Emprestimo(livro1, aluno, "16/04/2026");
        emp1.exibirResumoEmprestimo();

        // Tentativa de emprestar livro já emprestado - Grasieli
        System.out.println("\n=== Tentativa de segundo empréstimo do mesmo livro ===");
        livro1.emprestar();

        // Empréstimo de livro para o professor - Grasieli
        System.out.println("\n=== Empréstimo para Professor ===");
        livro2.emprestar();
        Emprestimo emp2 = new Emprestimo(livro2, professor, "16/04/2026");
        emp2.exibirResumoEmprestimo();

        // Devolução - Grasieli
        System.out.println("\n=== Devolução ===");
        emp1.registrarDevolucao("17/04/2026");
        System.out.println("Disponibilidade do livro 1 após devolução:");
        livro1.exibirInformacoes();
    }
}