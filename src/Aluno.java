// Grasi
public class Aluno extends Usuario {
    private String curso;

    public Aluno(String nome, String id, String curso) {
        super(nome, id);
        this.curso = curso;
    }

    @Override
    public void exibirTipoUsuario() {
        System.out.println("Usuário: " + nome + " (Aluno)");
        System.out.println("Curso: " + curso);
    }
}