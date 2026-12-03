/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author zhenming
 */
import java.util.Scanner;
import java.util.Random;

public class Question5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int[] num = new int[20];
        System.out.println("A list of 20 random integer within 0 to 100);");
        for (int i = 0; i < num.length; i++) {
            num[i] = rand.nextInt(101);
            System.out.print(num[i] + ", ");
        }

        
        
        int temp;
        int count = 0;
        boolean sort = true;
        while (sort) {
            for (int i = 0; i < num.length - 1; i++) {
                if (num[i] < num[i + 1]) {
                    temp = num[i];
                    num[i] = num[i + 1];
                    num[i + 1] = temp;
                    count += 1;
                }
            }
            if(count == 0){
                    sort = false;
                }
            count = 0;
        }
        
        
        System.out.println("\nArray in descending order");
        for (int i = 0; i < num.length; i++) {
            System.out.print(num[i]+", ");
        }
        
        
        int diCount = 0;
        boolean found = false;
        System.out.print("\nEnter a number to search: ");
        int key = sc.nextInt();
        for (int i = 0; i < num.length; i++) {
            diCount++;
            if(num[i] == key){
                System.out.println(key+ " found");
                found = true;
                break;
            }
        }
        if (found == false){
            System.out.println(key+" did not found");
        }
        System.out.println("Linear Search - " + diCount + " loop(s)");
        
        
        int biCount = 0;
        int hi = num.length;
        int lo = 0;
        for (int i = 0; i < num.length; i++) {
            int mid = lo + (hi-lo)/2;
            biCount ++;
            if(key > num[mid]){
                hi = mid - 1;
            }
            else if(key < num[mid]){
                lo = mid +1;
            }
            else if(key == num[mid]){
                System.out.println(key+ " found");
                found = true;
                break;
            }
        }
        if(found == false){
            System.out.println(key+" did not found");
        }
        System.out.println("Binary Search - " + biCount + " loop(s)");
    }
}
