# Sistema de Biblioteca em Java

Implemente um sistema de biblioteca em Java com base nas matrizes:

- **USUARIO**(matricula, nome, curso)
- **LIVRO**(titulo, autor, ano, quantidade)
- **EMPRESTIMO**(id, matricula, titulo, autor, ano, data_emprestimo, data_prevista, data_devolucao)

---

## Requisitos

### Composição
- **Emprestimo** deve conter **Usuario** e **Livro** (objetos “tem-um”).

### Herança/Polimorfismo
- Classe base **Usuario** (abstrata), com método polimórfico `getPrazoDias()`.
- Subclasses: **Aluno** e **Professor**, com prazos diferentes (ex.: 7 e 14 dias).

### Funcionalidades mínimas
- Cadastrar usuários e livros.
- Realizar empréstimo (gerar **Emprestimo** com `dataPrevista` conforme o prazo do tipo de usuário).
- Atualizar estoque (decrementar ao emprestar; incrementar ao devolver).
- Listar todos os empréstimos em andamento (sem `dataDevolucao`).

---

## Dica
- Mantenha mensagens claras ao usuário.
- Faça validações (ex.: não emprestar se `quantidade == 0`).  
