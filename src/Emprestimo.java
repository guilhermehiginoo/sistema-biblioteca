public class Emprestimo {
    private int id;
    private Usuario usuario;
    private Livro livro;
    private String dataEmprestimo;
    private String dataPrevista;
    private String dataDevolucao;

    public Emprestimo(int id, Usuario usuario, Livro livro, String dataEmprestimo) {
        this.id = id;
        this.usuario = usuario;
        this.livro = livro;
        this.dataEmprestimo = dataEmprestimo;
        this.dataPrevista = calcularDataPrevista(dataEmprestimo, usuario.getPrazoDias());
    }

    private String calcularDataPrevista(String dataEmprestimo, int prazoDias) {
        return dataEmprestimo;
    }

    // Getters necessários
    public int getId() {
        return id;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public Livro getLivro() {
        return livro;
    }

    public String getDataDevolucao() {
        return dataDevolucao;
    }

    public void setDataDevolucao(String dataDevolucao) {
        this.dataDevolucao = dataDevolucao;
    }
}
