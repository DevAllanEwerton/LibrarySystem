package com.allandev.librarysystem;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        boolean start = true;
        int opcao = 0;
        Scanner sc = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();

        while (start) {

            System.out.println("======= Biblioteca =========");
            System.out.println("");
            System.out.println("1 - Cadastrar livro.");
            System.out.println("0 - Sair.");
            System.out.println("");
            System.out.println("Digite abaixo a opção desejada:");
            try {
                opcao = sc.nextInt();
                switch (opcao) {
                    case 1:
                        sc.nextLine();

                        System.out.println("======== Cadastro de livros ==========");
                        System.out.println("");

                        try {
                            System.out.println("Digite abaixo o titulo do livro:");
                            String titulo = sc.nextLine();
                            Validador.texto("titulo", titulo);
                            System.out.println("");

                            System.out.println("Digite abaixo o nome do autor:");
                            String autor = sc.nextLine();
                            Validador.texto("autor", autor);
                            System.out.println("");

                            System.out.println("Digite abaixo o nome do isbn:");
                            String isbn = sc.nextLine();
                            Validador.texto("ISBN", isbn);
                            System.out.println("");

                            System.out.println("Digite abaixo o nome do quantidade de exemplares:");
                            int quantidadeTotal = sc.nextInt();
                            sc.nextLine();
                            Validador.quantidade("quantidade total", quantidadeTotal);
                            System.out.println("");

                            biblioteca.adicionarLivro(new Livro(titulo, autor, isbn, quantidadeTotal));

                            System.out.println("O Livro: " + titulo + "  foi adicionado com sucesso!");

                            System.out.println("Aperte Enter para continuar.");
                            sc.nextLine();

                        } catch (IllegalArgumentException | IllegalStateException e) {
                            System.out.println(e.getMessage());

                            System.out.println("");

                            System.out.println("Aperte Enter para continuar.");
                            sc.nextLine();
                        }
                        break;

                    case 0:
                        System.out.println("Sistema encerrado obrigado e volte sempre.");
                        start = false;
                        break;

                    default:
                        sc.nextLine();
                        System.out.println("Opção invalida!");
                        System.out.println("Digite os numero correspondente a operação deseja");
                        System.out.println("Aperte Enter para continuar.");
                        sc.nextLine();
                }
            } catch (InputMismatchException e) {
                System.out.println("Opção invalida!");
                System.out.println("Digite apenas o numero correspondente a operação deseja");
                opcao = 0;
                sc.nextLine();
                System.out.println("Aperte Enter para continuar.");
                sc.nextLine();
            }
        }
    }
}