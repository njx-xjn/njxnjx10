/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l4;

/**
 *
 * @author njxnj
 */
import java.util.Scanner;
public class L4Q7 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.print("Enter principal amount: ");
        double principal=sc.nextDouble();
        System.out.print("Enter interest in %: ");
        double i=sc.nextDouble();
        System.out.print("Enter total number of month(s): ");
        int N=sc.nextInt();
        
        double M=(principal*i/1200)/(1-Math.pow(1+i/1200,-N));
        double C,L,R,total_i=0;
        
        System.out.println("Month\tMonthly Payment\t\tPrincipal\tInterest\t\tUnpaid Balance\t\tTotal Interest");
        
        for (int n=1;n<=N;n++){
            C=M*Math.pow(1+i/1200,n-1-N);
            L=M-C;
            R=L/(i/1200)-C;
            total_i+=L;
            System.out.printf("%-5d\t%15.2f\t\t%9.2f\t%8.2f\t\t%14.2f\t\t%14.2f%n",n,M,C,L,R,total_i);
        }        
    }
}
