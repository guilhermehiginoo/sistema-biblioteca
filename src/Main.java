public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        biblioteca.cadastrarAluno(123, "João Silva", "Engenharia");
        biblioteca.cadastrarProfessor(456, "Maria Santos", "Computação");

        biblioteca.cadastrarLivro("Java: Como Programar", "Deitel", "2020", 3);
        biblioteca.cadastrarLivro("Clean Code", "Robert Martin", "2008", 1);

        biblioteca.realizarEmprestimo(123, "Java: Como Programar", "2024-01-15");
        biblioteca.realizarEmprestimo(456, "Clean Code", "2024-01-15");

        biblioteca.listarEmprestimosAndamento();
    }
}
