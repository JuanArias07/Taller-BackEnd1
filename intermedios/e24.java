package intermedios;

import java.util.Scanner;

public class e24 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=0,suma=0;
        System.out.println("Numero:");
        n=sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            if (i%2==0){
                suma+=i;
            }
        }
        System.out.println("Suma de pares:" + suma);
    }
}
