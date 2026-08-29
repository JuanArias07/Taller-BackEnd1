package basicos;

import java.util.Scanner;

public class e3 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double celsius=0, fahren=0;
        System.out.println("Celsuis:");
        celsius = sc.nextDouble();
        fahren=(celsius * 9/5)+32;
        System.out.println("Fahrenheit:");
        System.out.printf("%.2f", fahren);
    }
}
