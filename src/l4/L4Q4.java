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
public class L4Q4 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        
        System.out.print("Enter year : ");
        int year=sc.nextInt();
        
        System.out.print("Enter the first day of the year : ");
        int day=sc.nextInt();
        
        int leap;
        if (year%4==0 && year%100!=0 || year%400==0)
            leap=1;
        else
            leap=0;
        
        for (int i=1;i<=12;i++){
            if (i==5 || i==8){
                if (i==5)
                    System.out.println("\n\n            MAY");
                else 
                    System.out.println("\n\n            AUG");
                System.out.println("---------------------------");
                System.out.println("SUN MON TUE WED THU FRI SAT");
                
                for (int j=0;j<day;j++)
                    System.out.print("    ");
        
                for (int k=1;k<=31;k++){
                    if ((k+day)%7==1)
                        System.out.print("\n");
                    System.out.printf("%3d ",k);
                }
                day=(day+31)%7;
            }
            else if (i==2)
                day=(day+28+leap)%7;
            else if (i==1 || i==3 || i==7)
                day=(day+31)%7;
            else
                day=(day+30)%7;
        }
        System.out.println("\n");
    }
}
