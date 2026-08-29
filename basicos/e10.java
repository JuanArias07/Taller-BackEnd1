package basicos;

import java.util.Scanner;

public class e10 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota;
        System.out.println("Definitiva:");
        nota = sc.nextDouble();
        if(nota>=3.0){
            System.out.println("GANO");
        }else{
            System.out.println("PERDIO");
        }
    }
}
