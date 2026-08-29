
package intermedios;

import java.util.Scanner;

public class e29 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        int anterior = 0;
        int actual = 1;
        int siguiente;

        System.out.println("¿Cuantos terminos desea mostrar?");
        n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print(anterior + " ");

            siguiente = anterior + actual;
            anterior = actual;
            actual = siguiente;
        }
    }
}