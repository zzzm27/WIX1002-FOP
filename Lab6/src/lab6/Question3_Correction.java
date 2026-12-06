/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;
/**
 *
 * @author zhenming
 */
import java.util.Arrays;
import java.util.Scanner;
public class Question3_Correction {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] num = new int[10];
        int[] reverse = new int[10];
        System.out.print("Enter integers: ");
        for (int i = 0; i < num.length; i++) {
            num[i] = sc.nextInt();
        }
        for (int i = 0; i < reverse.length; i++) {
            reverse[i] = reverse(num, i);
        }
        System.out.println(Arrays.toString(reverse));
    }

    public static int reverse(int[] num, int i) {
        int reverse = 0;
        int digit;
        while (num[i] != 0) {
            digit = num[i] % 10;
            reverse = reverse * 10 +digit;
            num[i] /= 10;
        }
        return reverse;
    }
}
