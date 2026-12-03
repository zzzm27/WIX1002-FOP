/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Random;
import java.util.Scanner;
import java.util.Arrays;
public class Question3 {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of Enployee: ");
        int N = sc.nextInt();
        
        int total_hours = 0;
        int[] hours = new int[7];
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < hours.length; j++) {
                hours[j] = rand.nextInt(8)+1;
                total_hours += hours[j];
            }
            System.out.println("Employee "+ (i+1) +" Work hour in seven days: " + Arrays.toString(hours));
            System.out.println("Employee "+ (i+1) +" Total hours: " + total_hours);
            total_hours = 0;
        }
    }
}
