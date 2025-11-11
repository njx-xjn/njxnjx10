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
public class Q6 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter radius : ");
        int r=sc.nextInt();
        System.out.print("Enter x : ");
        int x=sc.nextInt();
        System.out.print("Enter y : ");
        int y=sc.nextInt();
        
        if (Math.sqrt(x*x+y*y)<=r)
            System.out.println("The point is inside the circle");
        else
            System.out.println("The point is not inside the circle");
    }
}
