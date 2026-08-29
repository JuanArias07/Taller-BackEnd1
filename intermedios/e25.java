package intermedios;

import java.util.Scanner;

public class e25 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        double suma=0,nota=0,promedio=0;
        double n=0;
        System.out.println("Numero de notas:");
        n=sc.nextInt();
        for (int i = 1; i <=n ; i++) {
            System.out.println("Nota #" + i);
            nota=sc.nextDouble();
            suma=suma+nota;
        }
        promedio=suma/n;
        System.out.println("Promedio: ");
        System.out.println(promedio);
    }
}
