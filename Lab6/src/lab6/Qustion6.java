/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab6;

/**
 *
 * @author zhenming
 */
  

    public class Qustion6 {

        public static boolean palindromic(int num) {
            for (int i = 2; i <= Math.sqrt(num); i++) {      //determine prime
                if (num % i == 0) {
                    return false;
                }
            }
            int digit = 0;
            int num_copy = num;
            while (num != 0) {                               //determine number of digit
                digit++;
                num = num / 10;
            }
            int[] value = new int[digit];
            for (int j = 0; j < digit; j++) {                //input digit value(reverse)
                value[j] = num_copy % 10;
                num_copy /= 10;
            }
            int count = 0;
            if (digit >= 2) {                                //if single digit direct accept
                for (int j = 0; j < digit / 2; j++) {        //determine whether symmetry
                    if (value[j] == value[digit - 1 - j]) {
                        count++;
                    }
                    if (count == digit / 2) {
                        return true;
                    }
                }
            }
            else{
                return true;
            }
            return false;
        }

    public static boolean emirp(int num) {
        if (palindromic (num)){                              //reject palindromic
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {          //determine prime
            if (num % i == 0) {
                return false;
            }
        }
        int newValue = 0;
        while (num != 0) {                                   //generate reverse value of original num
            int digitValue = num % 10;
            newValue = newValue * 10 + digitValue;
            num /= 10;
        }
        for (int j = 2; j <= Math.sqrt(newValue); j++) {     //determine whether new num is prime
            if (newValue % j == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int num = 2;
        int count = 0;
        System.out.print("Palindromic prime: ");
        while (count < 20) {
            if (palindromic(num)) {
                System.out.print(num + ", ");
                count++;
            }
            num++;
        }
        System.out.println();
        int num2 = 2;
        count = 0;
        System.out.print("Emirp prime: ");
        while (count < 20) {
            if (emirp(num2)) {
                count++;
                System.out.print(num2 + ", ");
            }
            num2++;
        }
    }
}