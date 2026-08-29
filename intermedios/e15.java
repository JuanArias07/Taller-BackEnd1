package intermedios;

import java.util.Scanner;

public class e15 {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1,n2,n3, aux=0,mayor=0;
        System.out.println("1:");
        n1=sc.nextInt();
        System.out.println("2:");
        n2=sc.nextInt();
        System.out.println("3:");
        n3=sc.nextInt();
        if(n1>n2){
            aux=n1;
            if(aux>n3){mayor=n1;}
        } else if (n2>n3) {
            aux=n2;
            if(aux>n1){mayor=n2;}
        }else{
            mayor=n3;
        }
        System.out.println("Mayor:");
        System.out.println(mayor);

    }
}
