/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author zhenming
 */
import java.util.Random;
import java.util.Scanner;

public class Question5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int ans = 0;
        int score = 0;
        while (ans >= 0) {
            int num1 = rand.nextInt(100);
            int num2 = rand.nextInt(100);
            System.out.println("Enter negative number to quit.");
            System.out.println(num1 + " x " + num2 + " = ");
            ans = sc.nextInt();
            if (calculate(num1, num2, ans)){
                score ++;
            }
        }
        System.out.println("Your score is "+ score);
    }
    
    public static boolean calculate(int num1, int num2, int ans){
        return (num1 * num2 == ans);
    }
}
