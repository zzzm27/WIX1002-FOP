/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Scanner;
public class Question5 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String[] arr_sentence = new String[5];
        for (int i = 0; i < arr_sentence.length; i++) {
            System.out.print("Enter sentence " + (i+1) + " :");
            arr_sentence[i] = sc.nextLine();
        }
        
        for (int i = arr_sentence.length - 1; i >= 0; i--) {
            System.out.println(arr_sentence[i]);
        }
    }
}
