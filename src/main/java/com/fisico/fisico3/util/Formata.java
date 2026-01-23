/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.fisico.fisico3.util;

/**
 *
 * @author POSITIVO
 */
public class Formata {

    /**
     * @param args the command line arguments
     */
    public static String formatarTelefone(String fone) {
    // 1. Remove qualquer caractere que não seja número
    String numeros = fone.replaceAll("[^\\d]", "");

    // 2. Verifica se tem os 11 dígitos necessários (2 DDD + 9 Número)
    if (numeros.length() == 11) {
        return String.format("(%s)%s-%s",
                numeros.substring(0, 2),
                numeros.substring(2, 7),
                numeros.substring(7));
    }
    
    // Retorna a string original se não tiver o tamanho certo para evitar erro
    return fone;
    }
    public static String formatarCPF(String cpf) {
    // Remove qualquer coisa que não seja número primeiro
    String numeros = cpf.replaceAll("[^\\d]", "");
    
    // Aplica a máscara se tiver os 11 dígitos
    if (numeros.length() == 11) {
        return numeros.replaceAll("(\\d{3})(\\d{3})(\\d{3})(\\d{2})", "$1.$2.$3-$4");
    }
    
    return cpf; // Retorna original caso não tenha 11 dígitos
}
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
