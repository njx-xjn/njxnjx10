/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l3;

/**
 *
 * @author njxnj
 */
import java.util.Scanner;
public class Q1 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter two integer number: ");
        int num1=sc.nextInt(), num2=sc.nextInt();
        System.out.print("Enter the operand: ");
        char ch=sc.next().charAt(0);
        
        switch (ch){
            case '+'->System.out.printf("%d %c %d = %d%n",num1,ch,num2,(num1+num2));
            case '-'->System.out.printf("%d %c %d = %d%n",num1,ch,num2,(num1-num2));
            case '*'->System.out.printf("%d %c %d = %d%n",num1,ch,num2,(num1*num2));
            case '/'->System.out.printf("%d %c %d = %d%n",num1,ch,num2,(num1/num2));
            case '%'->System.out.printf("%d %c %d = %d%n",num1,ch,num2,(num1%num2));
            default->System.out.println("Error");
            
        }
        
    }
    
}
