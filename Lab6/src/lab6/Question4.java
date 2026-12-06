/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author zhenming
 */
public class Question4 {

    public static void main(String[] args) {
        int combo1[] = {24, 8};
        int combo2[] = {200, 625};
        System.out.println(EA(combo1));
        System.out.println(EA(combo2));
    }

    public static int EA(int[] combo) {
        int gcd = 1;
        int common = 1;
        while (true) {
            if (combo[0] % 7 == 0 && combo[1] % 7 == 0) {
                common = 7;
                combo[0] /= 7;
                combo[1] /= 7;
            } else if (combo[0] % 5 == 0 && combo[1] % 5 == 0) {
                common = 5;
                combo[0] /= 5;
                combo[1] /= 5;
            } else if (combo[0] % 3 == 0 && combo[1] % 3 == 0) {
                common = 3;
                combo[0] /= 3;
                combo[1] /= 3;
            } else if (combo[0] % 2 == 0 && combo[1] % 2 == 0) {
                common = 2;
                combo[0] /= 2;
                combo[1] /= 2;
            } else {
                break;
            }
            gcd = gcd * common;
        }
        return gcd;
    }
}
