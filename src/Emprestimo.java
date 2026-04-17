// Rafa
public class Emprestimo {
    private Livro livro;
    private Usuario usuario;
    private String dataEmprestimo;
    private String dataDevolucao;

    public Emprestimo(Livro livro, Usuario usuario, String dataEmprestimo) {
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = dataEmprestimo;
    }

    public void exibirResumoEmprestimo() {
        System.out.println("\nResumo do Empréstimo:");
        System.out.println("Livro: " + livro.getTitulo());
        usuario.exibirTipoUsuario();
        System.out.println("Data do Empréstimo: " + dataEmprestimo);
        if (dataDevolucao != null) {
            System.out.println("Data de Devolução: " + dataDevolucao);
        }
    }

    public void registrarDevolucao(String dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
        livro.devolver();
    }
}