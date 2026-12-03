/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Arrays;
import java.util.Random;

public class Question2 {

    public static void main(String[] args) {
        Random rand = new Random();
        int[] num = new int[10];
        for (int i = 0; i < 10; i++) {
            num[i] = rand.nextInt(20);
        }
        
        
        int key;
        for (int j = 0; j < num.length; j++) {         //search any one is duplicate
            key = num[j];                              //avoid search itself
            for (int i = 0; i < num.length; i++) {
                if (i != j) {
                    if (key == num[i]) {
                        num[i] = rand.nextInt(20);     //if exist, generate new num to replace
                        i = 0;                         //reset the search system to ensure all the num is not duplicate
                    }
                }
            }
        }
        System.out.println(Arrays.toString(num));
    }
}
