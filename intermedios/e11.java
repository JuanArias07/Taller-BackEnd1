package intermedios;

import java.util.Scanner;

public class e11 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int numero;
        String clasificacion;
        System.out.println("Numero:");
        numero=sc.nextInt();
        int aux=numero%2;
        if(numero>0){
            clasificacion="Positivo";
            if (aux==0){ clasificacion="Positivo par";}else{clasificacion="Positivo Impar";}
        } else if (numero<0) {
            clasificacion="Negativo";
        } else{
            clasificacion="Cero";
        }
        System.out.println(clasificacion);
    }
}
