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
public class L4Q5 {
    public static void main(String[] args) {
        Random r=new Random();
        int score[]={0,0};
        int player=0,roll;
        while (true){
            System.out.println("Player "+(player+1)+" turn");
            roll=r.nextInt(6)+1;
            System.out.println("Rolled : "+roll);
            score[player]+=roll;
            System.out.println("Player "+(player+1)+" score : "+score[player]+"\n");
            
            if (score[player]>100){
                System.out.println("Player "+(player+1)+" wins!");
                break;
            }
            
            if (roll==6)
                System.out.println("Roll again!");
            else
                player=1-player;
        }
        
    }
}
