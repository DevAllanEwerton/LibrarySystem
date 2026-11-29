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
            throw  new IllegalArgumentException("A quantidade não pode ser menor que 0.");
        if (titulo == null || titulo.isBlank())
            throw new IllegalArgumentException("O campo titulo nao pode estar vazio.");
        if (autor == null || autor.isBlank())
            throw new IllegalArgumentException("O campo autor nao pode estar vazio.");
        if (isbn == null || isbn.isBlank())
            throw new IllegalArgumentException("O campo isbn nao pode estar vazio.");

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
        if (titulo == null || titulo.isBlank())
            throw new IllegalArgumentException("O titulo nao pode estar vazio.");
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        if (autor == null || autor.isBlank())
            throw new IllegalArgumentException("O campo autor nao pode estar vazio.");
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        if (isbn == null || isbn.isBlank())
            throw new IllegalArgumentException("O campo isbn nao pode estar vazio.");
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
