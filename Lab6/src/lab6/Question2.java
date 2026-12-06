/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author zhenming
 */
import java.util.Scanner;

public class Question2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        System.out.print("Enter character: ");
        char c = sc.next().charAt(0);
        multiPrint(n, c);
    }

    public static void multiPrint(int n, char c) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j <= i; j++) {
                System.out.print(c);
            }
            System.out.println();
        }
        System.out.println("-----------------");
        for (int i = 0; i < n; i++) {
            for (int k = 0; k < i; k++) {
                System.out.print(" ");
            }
            for (int j = i; j < (2 * n - i); j++) {
                System.out.print(c);
            }
            System.out.println();
        }
        System.out.println("-----------------");
        for (int i = 1; i <= n * 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = i; k < n * 2; k++) {
                    System.out.print(" ");
                }
                for (int l = 0; l < 2 * i - 1; l++) {
                    System.out.print(c);
                }
                for (int m = i; m < (4 * n - 1); m++) {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        for (int i = 1; i <= n * 4; i++) {
            for (int j = 1; j < i; j++) {
                System.out.print(" ");
            }
            for (int j = i; j <= 7 * n + 1 - i; j++) {
                System.out.print(c);
            }
            for (int k = 0; k < 3 * n - 3; k++) {
                System.out.print(c);
            }
            System.out.println();
        }
    }
}
