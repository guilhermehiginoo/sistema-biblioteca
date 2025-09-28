public class Livro {
    private String titulo;
    private String autor;
    private String ano;
    private int quantidade;

    public Livro(String titulo, String autor, String ano, int quantidade) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.quantidade = quantidade;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getAno() {
        return ano;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public boolean temEstoque() {
        return quantidade > 0;
    }

    public void decrementarQuantidade() {
        if (quantidade > 0) quantidade--;
    }

    public void incrementarQuantidade() {
        quantidade++;
    }

    @Override
    public String toString() {
        return titulo + " - " + autor + " (" + ano + ") - Qtd: " + quantidade;
    }
}
