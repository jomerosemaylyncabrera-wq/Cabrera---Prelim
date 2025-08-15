
package jomecabrera;

import java.util.Scanner;

public class JomeCabrera {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter principal amount: ");
        float pa = sc.nextFloat();
        System.out.println("enter annual interest rate(%): ");
        float ir = sc.nextFloat();
        
         float tot = pa * (ir / 100f);
        System.out.printf("Interest for one year: %.2f%n", tot);
    }
    
}
