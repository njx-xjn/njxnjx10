/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package l3;

/**
 *
 * @author njxnj
 */
import java.util.Random;
public class Q2 {
    public static void main(String[] args) {
        Random r=new Random();
        int rand=r.nextInt(6);
        switch (rand){
            case 0->System.out.println(rand+" is zero");
            case 1->System.out.println(rand+" is one");
            case 2->System.out.println(rand+" is two");
            case 3->System.out.println(rand+" is three");
            case 4->System.out.println(rand+" is four");
            default->System.out.println(rand+" is five");
        }
    }
}
