public abstract class Usuario {
    protected int matricula;
    protected String nome;
    protected String curso;

    public Usuario(int matricula, String nome, String curso) {
        this.matricula = matricula;
        this.nome = nome;
        this.curso = curso;
    }

    public abstract int getPrazoDias();

    public int getMatricula() {
        return matricula;
    }

    public String getNome() {
        return nome;
    }

    public String getCurso() {
        return curso;
    }
}
