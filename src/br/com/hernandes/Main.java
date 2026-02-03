package br.com.hernandes;

import br.com.hernandes.validator.Validator;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("=== DETECTOR DE CPF / CNPJ ===");
        System.out.print("Digite o número: ");

        String input = scanner.nextLine();

        if (input.length() <= 11) {
            boolean valido = Validator.isCPF(input);
            System.out.println(valido ? "CPF VÁLIDO!" : "CPF INVÁLIDO!");
        } else {
            boolean valido = Validator.isCNPJ(input);
            System.out.println(valido ? "CNPJ VÁLIDO!" : "CNPJ INVÁLIDO!");
        }

        scanner.close();
    }
}

