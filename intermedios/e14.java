package intermedios;

import java.util.Scanner;

public class e14 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int compra=0;
        double descuento;
        System.out.println("Valor compra:");
        compra=sc.nextInt();
        if (compra<=50000){
            descuento=0;
        } else if (compra>50001 && compra<150000) {
            descuento=0.05;
        } else if (compra>150001 && compra<300000) {
            descuento=0.1;
        }else{
            descuento=0.15;
        }
        double neto=compra-(compra*descuento);
        System.out.println("*****************");
        System.out.println("Compra:" + compra);
        System.out.println("Decuento:" + descuento);
        System.out.println("Neto:" + neto);
    }
}
