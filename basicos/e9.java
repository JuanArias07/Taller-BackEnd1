package basicos;

import java.util.Scanner;

public class e9 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int edad=0;
        System.out.println("Edad:");
        edad=sc.nextInt();
        if (edad>18){
            System.out.println("Mayor de edad");
        }else{
            System.out.println("Menor de edad");
        }
    }
}
