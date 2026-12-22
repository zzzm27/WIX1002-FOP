/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab7;

/**
 *
 * @author zhenming
 */
import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class Question6 {

    public static void main(String[] args) {
        File product = new File("product.txt");
        File order = new File("order.txt");
        String[][] pr_info = new String[1000][];
        String[][] or_info = new String[1000][];
        int pr_index = 0;
        int or_index = 0;
        try (Scanner pr = new Scanner(product); Scanner or = new Scanner(order)) {
            while (pr.hasNext()) {
                String current = pr.nextLine();
                pr_info[pr_index] = current.split(",");
                pr_index++;
            }
            while (or.hasNext()) {
                String current = or.nextLine();
                or_info[or_index] = current.split(",");
                or_index++;
            }
        } catch (IOException er) {
            System.out.println("Error: " + er.getMessage());
        }

        String[] table = {"ProductID", "ProductName", "OrderQuantity", "PricePerUnit", "TotalPrice"};
        for (int i = 0; i < table.length; i++) {
            System.out.printf("%-16s", table[i]);
        }
        System.out.println();

        for (int i = 0; i < pr_index; i++) {
            for (int j = 0; j < or_index; j++) {
                if (or_info[j][1].equalsIgnoreCase(pr_info[i][0])) {
                    int qty = Integer.parseInt(or_info[j][2]);
                    double price = Double.parseDouble(pr_info[i][2]);
                    double total = (double) qty * price;
                    System.out.printf("%-16s%-16s%-16d%-16.2f%-16.2f%n", pr_info[i][0], pr_info[i][1], qty, price, total);
                }
            }
        }
    }
}
