package basicos;

import java.util.Scanner;

public class e7 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero=0;
        System.out.println("Numero:");
        numero= sc.nextInt();
        int x=numero%2;
        if(x==0){
            System.out.println("ES PAR");
        }else{
            System.out.println("ES IMPAR");
        }
    }
}
