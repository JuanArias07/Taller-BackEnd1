package intermedios;

import java.util.Scanner;

public class e22 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n;
        long factorial = 1;

        System.out.println("Numero:");
        n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            factorial *= i;
        }

        System.out.println("Factorial: " + factorial);
        }
    }

