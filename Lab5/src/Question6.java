/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Scanner;
public class Question6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of raw of Pascal Triangle to generate: ");
        int nTri = sc.nextInt();
        int[][] matric = new int[nTri][nTri];
        for (int i = 0; i < matric.length; i++) {
            matric[i][0] = 1;
            matric[i][i] = 1;
            for (int j = 1; j < i; j++) {
                matric[i][j] = matric[i-1][j] + matric[i-1][j-1];
            }
        }
        
        
        for (int i = 0; i < matric.length; i++) {
            for (int j = 0; j < matric.length; j++) {
                System.out.print(matric[i][j] + " ");
            }
            System.out.println();
        }
    }
}
