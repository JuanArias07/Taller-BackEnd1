package intermedios;

import java.util.Scanner;

public class e23 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int opcion=0;
        do {
            System.out.println("MENU");
            System.out.println("1.Sumar");
            System.out.println("2. Restar");
            System.out.println("3. salir");
            System.out.println("Ingrese su opcion:");
            opcion=sc.nextInt();
            switch (opcion){
                case 1:
                    int n1,n2;
                    System.out.println("Primero");
                    n1=sc.nextInt();
                    System.out.println("Segundo");
                    n2=sc.nextInt();
                    System.out.println("Resultado suma:" + (n1+n2));
                    break;
                case 2:
                    System.out.println("Primero");
                    n1=sc.nextInt();
                    System.out.println("Segundo");
                    n2=sc.nextInt();
                    System.out.println("Resultado resta:" + (n1-n2));
                    break;
                case 3:
                    System.out.println("VUELVA PRONTO");
                    break;
                default:
                    System.out.println("FUERA DE PARAMETRO");
                    break;
            }
        }while (opcion!=3);
    }
}
