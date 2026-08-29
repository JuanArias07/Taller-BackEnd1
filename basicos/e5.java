package basicos;

import java.util.Scanner;

public class e5 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1,n2,n3,prom;
        int i=1;
        System.out.println("Nota #" + (i));
        n1 = sc.nextDouble();
        System.out.println("Nota #" + (i+1));
        n2 = sc.nextDouble();
        System.out.println("Nota #" + (i+2));
        n3 = sc.nextDouble();
        prom=(n1+n2+n3)/3.0;
        System.out.println("PROMEDIO:");
        System.out.printf("%.1f", prom);
    }
}
