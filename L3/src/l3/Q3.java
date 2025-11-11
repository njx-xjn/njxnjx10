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
public class Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter Sales Volume : ");
        double sale=sc.nextDouble();
        double commission;
        if (sale<=100)
            commission=sale*0.05;
        else if (sale<=500)
            commission=sale*0.075;
        else if (sale<=1000)
            commission=sale*0.1;
        else
            commission=sale*0.125;
        
        System.out.printf("Commission : RM %.2f%n",commission);
    }
}
