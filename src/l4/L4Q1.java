/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4;

/**
 *
 * @author njxnj
 */
import java.util.Scanner;
public class L4Q1 {

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int num=sc.nextInt();
        System.out.print("The factors are: ");
        for(int i=1;i<=num;i++){
            if (num%i==0){
                if (num==i)
                    System.out.print(num);
                    else
                        System.out.print(i+" ");
            }
        }
    }
    
}
