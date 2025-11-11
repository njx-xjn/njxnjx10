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
public class L4Q8 {
    public static void main(String[] args) {
        Random r=new Random();
        int n=r.nextInt(101);
        System.out.println("First "+n+" prime number :");
        
        int count=0,num=2;
        boolean status;
        while (count<n){
            status=true;
            for (int i=2;i<=num/2;i++){
                if (num%i==0){
                    status=false;
                    break;
                }
            }
            if (status){
                System.out.print(num+" ");
                count++;
            }
            num++;
        }
            
        
    }
}
