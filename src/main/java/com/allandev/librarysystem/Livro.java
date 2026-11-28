package com.allandev.librarysystem;

import java.util.UUID;

public class Livro {
    private UUID id;
    private String titulo;
    private String autor;
    private String isbn;
    private int quantidadeTotal;
    private int quantidadeDisponivel;

    public Livro(String titulo, String autor, String isbn, int quantidadeTotal) {
        if (quantidadeTotal<0)
            throw  new IllegalArgumentException("Quantidade não pode ser menor que 0.");

        this.id = UUID.randomUUID();
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.quantidadeTotal = quantidadeTotal;
        this.quantidadeDisponivel = quantidadeTotal;


    }

    public void registrarEmprestimo(){
        if (quantidadeDisponivel ==0)
            throw new IllegalStateException("Não há livros disponíveis.");
        quantidadeDisponivel--;
    }

    public void registrarDevolucao(){
        if (quantidadeDisponivel == quantidadeTotal)
            throw new IllegalStateException("Não há empréstimos pendentes para este livro.");

        quantidadeDisponivel++;

    }

    public UUID getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public void setQuantidadeTotal(int quantidadeTotal) {
        if (quantidadeTotal < 0)
            throw new IllegalArgumentException("A quantidade total não pode ser menor que 0.");
        if (quantidadeTotal < quantidadeDisponivel)
            throw new IllegalArgumentException("Quantidade total não pode ser menor que quantidade disponivel.");

        this.quantidadeTotal = quantidadeTotal;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

}
