/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

import java.util.Scanner;
public class Question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of n: ");
        int n = sc.nextInt();
        printTriangle(n);
    }
    public static void printTriangle(int n){
        int total = 0;
        for (int i = 1; i <= n; i++) {
            total = total + i;
        }
        System.out.println(total);
    }
}
