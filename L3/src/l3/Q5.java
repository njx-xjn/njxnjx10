/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l3;

/**
 *
 * @author njxnj
 */
import java.util.Scanner;
public class Q5 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a : ");
        double a=sc.nextDouble();
        System.out.print("Enter b : ");
        double b=sc.nextDouble();
        System.out.print("Enter c : ");
        double c=sc.nextDouble();
        System.out.print("Enter d : ");
        double d=sc.nextDouble();
        System.out.print("Enter e : ");
        double e=sc.nextDouble();
        System.out.print("Enter f : ");
        double f=sc.nextDouble();
        if (a*d-b*c!=0){
            double x=(e*d-b*f)/(a*d-b*c);
            double y=(a*f-e*c)/(a*d-b*c);
            System.out.printf("%nx = %.2f%n",x);
            System.out.printf("y = %.2f%n",y);
        }
        else
            System.out.println("The equation has no solution");
    }
}
