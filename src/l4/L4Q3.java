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
public class L4Q3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a score [negative score to quit]:");
        int score=sc.nextInt();
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE,count=0;
        double sum=0,sumSquare=0;
        sc.nextLine();
        while(score>=0){
            if (score<min)
                min=score;
            if (score>max)
                max=score;
            sum+=score;
            sumSquare+=score*score;
            ++count;
            
            System.out.print("Enter a score [negative score to quit]:");
            score=sc.nextInt();
            sc.nextLine();
        }
        double avg=sum/count;
        double v=(sumSquare-sum*sum/count)/(count-1);
        double s=Math.sqrt((sumSquare-sum*sum/count)/(count-1));
        System.out.println("\nMinimum Score: "+min);
        System.out.println("Maximum Score: "+max);
        System.out.printf("Average Score: %.2f%n",avg);
        System.out.printf("Standard Deviation: %.2f%n",s);
        
        
    }
}
