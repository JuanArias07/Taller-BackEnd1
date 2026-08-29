package basicos;

import java.util.Scanner;

public class e20 {
    static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=0,aux=0;
        System.out.println("Numero:");
        n=sc.nextInt();
        for (int i = 1; i <= n; i++) {
            aux=aux+i;
        }
        System.out.println("Acumulado:" + aux);
    }
}
