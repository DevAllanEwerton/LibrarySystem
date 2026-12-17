package com.allandev.librarysystem;
import java.util.UUID;

import java.time.LocalDate;

public class Emprestimos {
    private final UUID id;
    private final Livro livro;
    private final Usuario usuario;
    private final LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private LocalDate dataDevolucaoReal;
    private int quantidadeRenovacoes;
    private StatusEmprestimo status;


    public Emprestimos(Livro livro, Usuario usuario) {
        if (livro == null || usuario == null)
            throw new IllegalArgumentException("O livro e o usuário não podem ser nulos.");

        this.id = UUID.randomUUID();
        this.livro = livro;
        this.usuario = usuario;
        this.dataEmprestimo = LocalDate.now();// Define a data de empréstimo como a data atual
        this.dataDevolucaoPrevista = this.dataEmprestimo.plusDays(10); // Define a data de devolução como 10 dias após a data de empréstimo
        this.quantidadeRenovacoes = 0;
        this.status = StatusEmprestimo.PENDENTE; // Define o status inicial como PENDENTE

    }

    public void renovarEmprestimo() {
        atualizarStatus(); // Atualiza o status antes de tentar renovar
        if (quantidadeRenovacoes >= 2) {
            throw new IllegalStateException("O empréstimo já foi renovado o número máximo de vezes.");
        }
        if (status == StatusEmprestimo.DEVOLVIDO) {
            throw new IllegalStateException("Não é possível renovar um empréstimo que já foi devolvido.");
        }
        quantidadeRenovacoes++;
        dataDevolucaoPrevista = dataDevolucaoPrevista.plusDays(7); // Adiciona 7 dias à data de devolução
    }

    public void atualizarStatus() {
        if (status == StatusEmprestimo.DEVOLVIDO) {
            return; // Se o status já for DEVOLVIDO, não faz nada
        }

        LocalDate hoje = LocalDate.now();
        if (hoje.isAfter(dataDevolucaoPrevista)) {
            status = StatusEmprestimo.ATRASADO;
        } else {
            status = StatusEmprestimo.PENDENTE;
        }
    }

    public void devolverLivro() {
        if (status == StatusEmprestimo.DEVOLVIDO) {
            throw new IllegalStateException("O livro já foi devolvido.");
        }
        this.livro.registrarDevolucao(); // Atualiza a quantidade disponível do livro
        dataDevolucaoReal = LocalDate.now(); // Define a data de devolução real como a data atual
        status = StatusEmprestimo.DEVOLVIDO;
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDate getDataEmprestimo() {
        return dataEmprestimo;
    }

    public LocalDate getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public LocalDate getDataDevolucaoReal() {
        return dataDevolucaoReal;
    }

    public StatusEmprestimo getStatus() {
        return status;
    }

    public int getQuantidadeRenovacoes() {
        return quantidadeRenovacoes;
    }

}
