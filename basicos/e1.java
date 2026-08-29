package basicos;

import java.util.Scanner;

public class e1 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        String nombre, edad, estatura;
        int aux, cedula=1025649129;
        boolean matriculado;
        System.out.println("Su nombre:");
        nombre=leer.nextLine();
        System.out.println("Su edad:");
        edad = leer.nextLine();
        System.out.println("Su estatura:");
        estatura = leer.nextLine();
        System.out.println("Ingrese su cedula:");
        aux= leer.nextInt();
        leer.nextLine();
        if (aux==cedula) {
            matriculado = true;
        }else {
            matriculado = false;
        }
        if(matriculado==true){
            System.out.println("Hola " + nombre);
            System.out.println("Usted tiene: " + edad + " años");
            System.out.println("Su estatura: " + estatura + "cm" );
            System.out.println("Usted se encuentra matriculado(a) :)");
        }else{
            System.out.println("Fuera de parametro :(");
        }


    }
}