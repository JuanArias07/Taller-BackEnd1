package basicos;

import java.util.Scanner;

public class e2 {
    static void main(String[] args) {
        double base, altura, area, perimetro;
        Scanner leer=  new Scanner(System.in);
        System.out.println("Ingrese la base del rectangulo:");
        base = leer.nextDouble();
        System.out.println("Ingrese la altura:");
        altura = leer.nextDouble();
        area=base*altura;
        perimetro=2*(base+altura);
        System.out.println("*****************************************");
        System.out.println("El rectangulo cuenta con una base de " + base + " cm, una altura de " + altura + " cm");
        System.out.println("El area es de:" + area + " cm");
        System.out.println("El perimetro es de: " + perimetro + " cm");
        System.out.println("******************************************");

    }
}
