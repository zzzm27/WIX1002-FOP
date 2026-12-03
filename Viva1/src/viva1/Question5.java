/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva1;
import java.util.Scanner;
public class Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int N, K;

        while (true) {
            System.out.print("Enter size N: ");
            N = sc.nextInt();
            System.out.print("Enter band thickness K: ");
            K = sc.nextInt();

            boolean validN = (N >= 5 && N <= 25 && N % 2 == 1);
            boolean validK = (K >= 1 && K <= 3 && K <= N / 2);

            if (!validN) {
                System.out.println("Error: N must be an odd number between 5 and 25.");
            }
            if (!validK) {
                System.out.println("Error: K must be between 1 and 3 and not more than N/2.");
            }

            if (validN && validK) {
                break;
            }
        }

        int mid = N / 2;

        for (int r = 0; r < N; r++) {
            for (int c = 0; c < N; c++) {
                int d = Math.abs(r - mid) + Math.abs(c - mid);

                if (d == 0) {
                    System.out.print("@");
                } else if (d <= mid) {
                    int band = (d / K) % 3;
                    if (band == 0) {
                        System.out.print("#");
                    } else if (band == 1) {
                        System.out.print("+");
                    } else {
                        System.out.print("o");
                    }
                } else {
                    if (r < mid && c < mid) {
                        System.out.print("/");
                    } else if (r < mid && c > mid) {
                        System.out.print("\\");
                    } else if (r > mid && c < mid) {
                        System.out.print("\\");
                    } else if (r > mid && c > mid) {
                        System.out.print("/");
                    }
                }
            }
            System.out.println();
        }
        sc.close();
    }
}

