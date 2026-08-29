package intermedios;

import java.util.Scanner;

public class e13 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int anio;
        String xx;
        System.out.println("Año:");
        anio = sc.nextInt();
        if( anio%400 == 0 ){
            xx="Bisiesto";
        } else if (anio%100 ==0) {
            xx="No bisiesto";
        }else if(anio%4==0){
            xx="Bisiesto";
        }else {
            xx="No bisiesto";
        }
        System.out.println(xx);
    }
}
