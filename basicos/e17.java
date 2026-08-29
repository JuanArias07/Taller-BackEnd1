package basicos;

import java.util.Scanner;

public class e17 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int numero=0;
        System.out.println("Numero:");
        numero=sc.nextInt();
        for (int i = 1; i <10 ; i++) {
            System.out.println(numero + "*" +i + ":" + (numero*i));
        }
    }
}
