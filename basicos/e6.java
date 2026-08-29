package basicos;

import java.util.Scanner;

public class e6 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double Cop=0, total;
        final double Tasa=3.066;
        System.out.println("Pesos colombianos");
        Cop = sc.nextDouble();
        total=Cop/Tasa;
        System.out.println("Dolares:");
        System.out.println(total);
    }
}
