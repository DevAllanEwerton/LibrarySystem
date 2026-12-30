package com.allandev.librarysystem;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    private List<Usuario> usuarios;
    private List<Livro> livros;
    private List<Emprestimos> emprestimos;

    public Biblioteca() {
        this.usuarios = new ArrayList<>();
        this.livros = new ArrayList<>();
        this.emprestimos = new ArrayList<>();
    }

    public void adicionarUsuario(Usuario usuario) {
        if (usuario == null)
            throw new IllegalArgumentException("O usuário não pode ser nulo.");
        for (Usuario usuarioExistente : usuarios) {
            if (usuario.getEmail().equalsIgnoreCase(usuarioExistente.getEmail()))
                throw new IllegalStateException("Já existe um usuario com esse email.");
        }
        this.usuarios.add(usuario);
    }

    public void adicionarLivro(Livro livro) {
        if (livro == null)
            throw new IllegalArgumentException("O livro não pode ser nulo.");
        for (Livro livroExistente : livros) {
            if (livro.getIsbn().equals(livroExistente.getIsbn())) {
                throw new IllegalStateException("Já existe esse ISBN cadastrado.");
            }
        }
        this.livros.add(livro);
    }

    public Emprestimos registrarEmprestimo(Livro livro, Usuario usuario) {
        if (livro == null || usuario == null)
            throw new IllegalArgumentException("O livro e o usuário não podem ser nulos.");
        if (!livros.contains(livro) || !usuarios.contains(usuario))
            throw new IllegalArgumentException("O livro ou usuário não encontrado.");
        Emprestimos emprestimo = new Emprestimos(livro, usuario);
        livro.registrarEmprestimo(); // Atualiza a quantidade disponível do livro
        this.emprestimos.add(emprestimo);
        return emprestimo;
    }

    public void devolverLivro(Emprestimos emprestimo) {
        validarEmprestimo(emprestimo);
        emprestimo.devolverLivro();
    }

    public Livro buscarLivroPorIsbn(String isbn) {
        Validador.texto("isbn", isbn);
        for (Livro livro : livros) {
            if (livro.getIsbn().equals(isbn))
                return livro;

        }
        throw new IllegalArgumentException("Livro não encontrado no estoque.");
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        Validador.email("email", email);
        for (Usuario usuario : usuarios) {
            if (usuario.getEmail().equalsIgnoreCase(email))
                return usuario;
        }
        throw new IllegalArgumentException("Nenhum usuário cadastrado com esse e-mail.");
    }

    public List<Emprestimos> listarEmprestimosEmAberto() {
        List<Emprestimos> emprestimosEmAberto = new ArrayList<>();
        for (Emprestimos emprestimo : emprestimos) {
            if (!emprestimo.getStatus().equals(StatusEmprestimo.DEVOLVIDO))
                emprestimosEmAberto.add(emprestimo);
        }
        return emprestimosEmAberto;
    }

    public void renovarEmprestimo(Emprestimos emprestimo) {
        validarEmprestimo(emprestimo);
        emprestimo.renovarEmprestimo();

    }

    private void validarEmprestimo(Emprestimos emprestimo) {
        if (emprestimo == null)
            throw new IllegalArgumentException("O emprestimo não pode ser nulo.");
        if (!emprestimos.contains(emprestimo))
            throw new IllegalArgumentException("Empréstimo não encontrado.");
    }

}

