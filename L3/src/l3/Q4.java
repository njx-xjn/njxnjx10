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
public class Q4 {
    public static void main(String[] args) {
        Random r=new Random();
        int player1=r.nextInt(6)+1;
        int dice;
        System.out.println("Player 1\nFirst roll : "+player1);
        System.out.println("Second roll : "+(dice=r.nextInt(6)+1));
        System.out.println("Total : "+(player1+=dice));
        
        int player2=r.nextInt(6)+1;
        System.out.println("\nPlayer 2\nFirst roll : "+player2);
        System.out.println("Second roll : "+(dice=r.nextInt(6)+1));
        System.out.println("Total : "+(player2+=dice));
        
        if (player1>player2)
            System.out.println("\nPlayer 1 wins!");
        else if (player2>player1)
            System.out.println("\nPlayer 2 wins!");
        else
            System.out.println("Draw");

    }
}
