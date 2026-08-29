package intermedios;

import java.util.Scanner;

public class e12 {
    static void main(String[] args) {
        Scanner leer = new Scanner(System.in);
        double peso, estatura,imc;
        System.out.println("peso:");
        peso = leer.nextDouble();
        System.out.println("estatura:");
        estatura = leer.nextDouble();
        imc=peso/(estatura*estatura);
        if(imc>=18.5 && imc<=50){
            if(imc<=18.5){
                System.out.println("BAJO PESO");
            }
            if (imc>=18.5 && imc <=24.9){
                System.out.println("NORMAL");
            }
            if(imc>=25 && imc <=29.9){
                System.out.println("SOBREPESO");
            }
            if(imc>30){
                System.out.println("OBESIDAD");
            }
        }else{
            System.out.println("PRESENTESE A URGENCIAS AHORA MISMO");
        }
    }
}
