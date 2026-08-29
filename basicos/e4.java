package basicos;

import java.util.Scanner;

public class e4 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double radio =0, area;
        System.out.println("Radio:");
        radio = sc.nextDouble();
        area= Math.PI * (radio*radio);
        System.out.println("Area:");
        System.out.printf("%.2f", area);
    }
}
