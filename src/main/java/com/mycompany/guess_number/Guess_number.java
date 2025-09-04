/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.guess_number;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class Guess_number {

    public static void main(String[] args) {
        int  Guess_number = 3;
        Scanner numguess = new Scanner(System.in);
        
        
        while(true){
            System.out.println("guess the number between 1 and 10");
            int guessed = numguess.nextInt();
            
            if (guessed == Guess_number){
                System.out.println("congrats!! you have won");
                break;
            }else{
                System.out.println("sorry you can try again");
            }
        }
        
    }
}
