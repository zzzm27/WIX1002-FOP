/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author zhenming
 */
public class Question4_Correction {
    public static void main(String[] args) {
        System.out.println(EA(24,8));
        System.out.println(EA(200,625));
    }
    public static int EA(int a, int b){
        while (b != 0) {
            int remainder = a % b;      //use a devide b until it = 0, that is devisor
            a = b;
            b = remainder;
        }
        return a;
    }
}
