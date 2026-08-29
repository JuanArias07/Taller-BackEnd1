package intermedios;

import java.util.Scanner;

public class e26 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int contra=1234,intentos=0,confir=0;
        do {
            System.out.println("Ingrese la clave");
            confir=sc.nextInt();
            if (confir==contra){
                System.out.println("ACCESO CONCEDIDO");
                intentos=4;
            }else{
                System.out.println("ERROR");
                intentos++;
            }
            if(intentos==3){
                System.out.println("Cuenta bloqueada");
            }
        }while (intentos<3);
    }
}
