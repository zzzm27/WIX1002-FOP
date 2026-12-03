/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Scanner;
import java.util.Random;
public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Enter number of student: ");
        int student = sc.nextInt();
        int[] score = new int [student];
        for (int i = 0; i < score.length; i++) {
            score[i] = rand.nextInt(100);
            System.out.println(score[i]);
        }
        
        
        
        double total = 0;
        double high = score[0];
        double low = score[0];
        for (int j = 0; j < score.length; j++) {
            total += score[j];
            if(score[j]>high){
                high = score[j];
            }
            if(score[j]<low){
                low = score[j];
            }
        }
        double average = (double)total/student;
        System.out.println("Highest = "+ high);
        System.out.println("Lowest = "+ low);
        System.out.println("Average = "+average);
        
        
    }
}
