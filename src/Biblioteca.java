import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuarios = new ArrayList<>();
    private List<Livro> livros = new ArrayList<>();
    private List<Emprestimo> emprestimos = new ArrayList<>();
    private int proximoIdEmprestimo = 1;

    public void cadastrarAluno(int matricula, String nome, String curso) {
        usuarios.add(new Aluno(matricula, nome, curso));
        System.out.println("Aluno cadastrado: " + nome);
    }

    public void cadastrarProfessor(int matricula, String nome, String curso) {
        usuarios.add(new Professor(matricula, nome, curso));
        System.out.println("Professor cadastrado: " + nome);
    }

    public void cadastrarLivro(String titulo, String autor, String ano, int quantidade) {
        livros.add(new Livro(titulo, autor, ano, quantidade));
        System.out.println("Livro cadastrado: " + titulo);
    }

    public boolean realizarEmprestimo(int matricula, String titulo, String dataEmprestimo) {
        Usuario usuario = buscarUsuario(matricula);
        Livro livro = buscarLivro(titulo);

        if (usuario == null) {
            System.out.println("Usuário não encontrado!");
            return false;
        }

        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return false;
        }

        if (!livro.temEstoque()) {
            System.out.println("Livro indisponível no estoque!");
            return false;
        }

        livro.decrementarQuantidade();
        Emprestimo emprestimo = new Emprestimo(proximoIdEmprestimo++, usuario, livro, dataEmprestimo);
        emprestimos.add(emprestimo);

        System.out.println("Empréstimo realizado! Prazo: " + usuario.getPrazoDias() + " dias");
        return true;
    }

    public void listarEmprestimosAndamento() {
        System.out.println("\n=== EMPRÉSTIMOS EM ANDAMENTO ===");
        for (Emprestimo emp : emprestimos) {
            if (emp.getDataDevolucao() == null) {
                System.out.println("ID: " + emp.getId() +
                        " | Usuário: " + emp.getUsuario().getNome() +
                        " | Livro: " + emp.getLivro().getTitulo());
            }
        }
    }

    private Usuario buscarUsuario(int matricula) {
        return usuarios.stream()
                .filter(u -> u.getMatricula() == matricula)
                .findFirst()
                .orElse(null);
    }

    private Livro buscarLivro(String titulo) {
        return livros.stream()
                .filter(l -> l.getTitulo().equalsIgnoreCase(titulo))
                .findFirst()
                .orElse(null);
    }
}
