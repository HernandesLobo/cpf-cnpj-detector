package br.com.hernandes.validator;

public class Validator {

    // Remove caracteres não numéricos
    private static String clean(String value) {
        return value.replaceAll("[^0-9]", "");
    }

    public static boolean isCPF(String cpf) {
        cpf = clean(cpf);

        if (cpf.length() != 11 || cpf.matches("(\\d)\\1{10}"))
            return false;

        try {
            int soma1 = 0, soma2 = 0;

            for (int i = 0; i < 9; i++) {
                int digito = cpf.charAt(i) - '0';
                soma1 += digito * (10 - i);
                soma2 += digito * (11 - i);
            }

            int dig1 = (soma1 * 10) % 11;
            if (dig1 == 10) dig1 = 0;

            soma2 += dig1 * 2;
            int dig2 = (soma2 * 10) % 11;
            if (dig2 == 10) dig2 = 0;

            return dig1 == (cpf.charAt(9) - '0') && dig2 == (cpf.charAt(10) - '0');
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean isCNPJ(String cnpj) {
        cnpj = clean(cnpj);

        if (cnpj.length() != 14 || cnpj.matches("(\\d)\\1{13}"))
            return false;

        try {
            int[] peso1 = {5,4,3,2,9,8,7,6,5,4,3,2};
            int[] peso2 = {6,5,4,3,2,9,8,7,6,5,4,3,2};

            int soma1 = 0, soma2 = 0;

            for (int i = 0; i < 12; i++) {
                int digito = cnpj.charAt(i) - '0';
                soma1 += digito * peso1[i];
                soma2 += digito * peso2[i];
            }

            int dig1 = soma1 % 11;
            dig1 = (dig1 < 2) ? 0 : 11 - dig1;

            soma2 += dig1 * peso2[12];
            int dig2 = soma2 % 11;
            dig2 = (dig2 < 2) ? 0 : 11 - dig2;

            return dig1 == (cnpj.charAt(12) - '0') && dig2 == (cnpj.charAt(13) - '0');
        } catch (Exception e) {
            return false;
        }
    }
}
