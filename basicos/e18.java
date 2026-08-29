package basicos;

import java.util.Scanner;

public class e18 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=0,i=1;
        System.out.println("Numero:");
        n=sc.nextInt();
        while (n>0){
            System.out.println(n);
            n=n-i;
        }

    }
}
