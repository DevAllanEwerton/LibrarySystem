package com.allandev.librarysystem;

import java.util.UUID;

public class Livro {
    private final UUID id;
    private String titulo;
    private String autor;
    private String isbn;
    private int quantidadeTotal;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, String isbn, int quantidadeTotal) {
        if (quantidadeTotal < 0)
            throw new IllegalArgumentException("A quantidade não pode ser menor que 0.");

        validarTexto("Título", titulo);
        validarTexto("Autor", autor);
        validarTexto("isbn", isbn);

        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeTotal;


    }

    public void registrarEmprestimo() {
        if (quantidadeDisponivel == 0)
            throw new IllegalStateException("Não há livros disponíveis.");
        quantidadeDisponivel--;
    }

    public void registrarDevolucao() {
        if (quantidadeDisponivel == quantidadeTotal)
            throw new IllegalStateException("Não há empréstimos pendentes para este livro.");

        quantidadeDisponivel++;

    }

    private void validarTexto(String campo, String texto) {
        if (texto == null || texto.isBlank())
            throw new IllegalArgumentException("O campo " + campo + " não pode ser vazio ou conter apenas espaços.");
    }

    public UUID getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        validarTexto("Titulo", titulo);
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        validarTexto("Autor", autor);
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        validarTexto("ISBN", isbn);
        this.isbn = isbn;
    }

    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public void setQuantidadeTotal(int quantidadeTotal) {
        int quantidadeEmprestada = this.quantidadeTotal - this.quantidadeDisponivel;

        if (quantidadeTotal < 0)
            throw new IllegalArgumentException("A quantidade total não pode ser menor que 0.");
        if (quantidadeTotal < quantidadeEmprestada) {
            throw new IllegalStateException("O novo estoque não pode ser menor que a quantidade de livros emprestados.");
        }

        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeTotal - quantidadeEmprestada;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

}
