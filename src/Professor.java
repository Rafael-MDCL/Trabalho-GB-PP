// Grasi
public class Professor extends Usuario {
    private String departamento;

    public Professor(String nome, String id, String departamento) {
        super(nome, id);
        this.id = id;
        this.departamento = departamento;
    }

    @Override
    public void exibirTipoUsuario() {
        System.out.println("Usuário: " + nome + " (Professor)");
        System.out.println("Departamento: " + departamento);
    }
}