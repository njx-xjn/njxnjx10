/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l4;

/**
 *
 * @author njxnj
 */
import java.util.Random;
public class L4Q6 {
    public static void main(String[] args) {
        Random r=new Random();
        int num=r.nextInt(100000000);
        int length=0, temp=1;
        while (temp<=num){
            length++;
            temp*=10;
        }
        System.out.println("Random Number : "+num);
        System.out.println("Number of Digits : "+length);
    }
}
