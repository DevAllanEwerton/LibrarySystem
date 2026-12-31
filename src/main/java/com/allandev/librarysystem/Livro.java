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

        Validador.texto("Título", titulo);
        Validador.texto("Autor", autor);
        Validador.texto("isbn", isbn);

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


    public UUID getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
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

    public void setIsbn(String isbn) {
        Validador.texto("ISBN", isbn);
        this.isbn = isbn;
    }

    public void setAutor(String autor) {
        Validador.texto("Autor", autor);
        this.autor = autor;
    }

    public void setTitulo(String titulo) {
        Validador.texto("Titulo", titulo);
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return "Livro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", isbn='" + isbn + '\'' +
                ", quantidadeTotal=" + quantidadeTotal +
                ", quantidadeDisponivel=" + quantidadeDisponivel +
                '}';
    }
}
