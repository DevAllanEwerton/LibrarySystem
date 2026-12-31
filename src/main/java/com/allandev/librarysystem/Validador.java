package com.allandev.librarysystem;

import java.util.List;

public class Validador {
    public static void texto(String campo, String texto) {
        if (texto == null || texto.isBlank())
            throw new IllegalArgumentException("O campo " + campo + " não pode ser vazio ou conter apenas espaços.");
    }
    public static void email(String campo, String email) {
        if (email == null || email.isBlank())
            throw new IllegalArgumentException("O campo " + campo + " não pode ser vazio ou conter apenas espaços.");

        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
        if (!email.matches(emailRegex))
            throw new IllegalArgumentException("O campo " + campo + " deve ser um email válido.");
    }
    public static void quantidade(String campo, int quantidade){
        if (quantidade < 0)
            throw new IllegalArgumentException("A quantidade não pode ser menor que 0.");
    }


}
