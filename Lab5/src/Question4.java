/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */

import java.util.Random;
public class Question4 {
    public static void main(String[] args) {
        System.out.println("3 by 3 Matrix");
        
        Random rand = new Random();
        int[][] matric = new int[3][3];
        for (int i = 0; i < matric.length; i++) {
            for (int j = 0; j < matric.length; j++) {
                matric[i][j] = rand.nextInt(10);
                System.out.print(matric[i][j]+" ");
            }
            System.out.println();
        }
        
        
        System.out.println("After rotates 90 degrees clockwise");
        
        for (int i = 0; i < matric.length; i++) {
            for (int j = 2; j >= 0; j--) {
                System.out.print(matric[j][i]+ " ");
            }
            System.out.println("");
        }
    }
}
