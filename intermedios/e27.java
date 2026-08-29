package intermedios;

import java.util.Scanner;

public class e27 {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=0,aux=0,cont=0;
        System.out.println("Numero:");
        n=sc.nextInt();
        for (int i = 2; i < (n-1) ; i++) {
            aux=n%i;
            if (aux==0){
                cont++;
            }
        }
        if (cont==0){
            System.out.println("Es primo");
        }else {
            System.out.println("No es primo");
        }
    }
}
