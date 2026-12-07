/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Random;
import java.util.Arrays;

public class Question6 {

    public static void main(String[] args) {
        Random rand = new Random();
        int dec = rand.nextInt(255);
        int remain = dec;
        int[] bi = new int[(dec / 2)+1];
        System.out.println(dec);
        System.out.println(bi.length);
        for (int i = bi.length - 1; i >= 0; i--) {
            if (remain % 2 == 0) {
                bi[i] = 0;
                remain /= 2;
            } else {
                bi[i] = 1;
                remain = remain / 2;
            }
        }
        int bi_empty = bi.length % 4;
        int exe_bi_empty = 0;
        int[][] oct = new int[(dec / 8) + 1][4];
        int l = 0;
        for (int i = 0; i < (dec / 8) + 1; i++) {
            Colume:
            for (int j = 0; j < 4; j++) {
                while (exe_bi_empty < bi_empty) {
                    oct[i][j] = 0;
                    exe_bi_empty++;
                    continue Colume;
                }
                oct[i][j] = bi[l];
                l++;
            }
        }
        System.out.print(Arrays.toString(bi));
        System.out.println(Arrays.deepToString(oct));
    }
}
