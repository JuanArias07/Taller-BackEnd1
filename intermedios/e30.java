package intermedios;

import java.util.Scanner;

public class e30 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double  cant=0, nota=0, suma=0, aprobados=0, reprobado=0;
        System.out.println("Cantidad alumnos:");
        cant=sc.nextDouble();
        for (int i = 1; i <=cant ; i++) {
            System.out.println("Ingrese una nota x alumno: (#" +i +")");
            nota= sc.nextDouble();
            if(nota>=3.0){
                aprobados++;
            }else {
                reprobado++;
            }
            suma+=nota;
        }
        System.out.println("CURSO");
        System.out.println("Aprobados: " + aprobados);
        System.out.println("Reprobados: " + reprobado);
        System.out.println("Promedio:" + (suma/cant));

    }
}
