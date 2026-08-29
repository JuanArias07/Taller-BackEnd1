package intermedios;

import java.util.Scanner;

public class e28 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        int invertido = 0;
        int digito;

        System.out.println("Numero:");
        numero = sc.nextInt();

        while (numero > 0) {
            digito = numero % 10;
            invertido = invertido * 10 + digito;
            numero /= 10;
        }

        System.out.println("Numero invertido: " + invertido);
    }
}