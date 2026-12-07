/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Scanner;
public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] arr_sentence = new String[5];
        for (int i = 0; i < arr_sentence.length; i++) {
            System.out.print("Enter sentence " + (i+1) + " :");
            arr_sentence[i] = sc.nextLine();
        }
        int count = 0;
        for (int i = 0; i < arr_sentence.length; i++) {
            if (arr_sentence[i].equalsIgnoreCase("the")){
                count++;
            }
        }
        System.out.println(count);
    }
}
