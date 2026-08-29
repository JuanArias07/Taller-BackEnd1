package basicos;

import java.util.Scanner;

public class e8 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero=0;
        System.out.println("Numero:");
        numero= sc.nextInt();
        if (numero==0){
            System.out.println("ES 0");
        } else if (numero>0) {
            System.out.println("Es positivo");
        }else {
            System.out.println("Es negativo");
        }
    }
}
