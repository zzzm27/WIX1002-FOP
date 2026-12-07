/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva2;

/**
 *
 * @author zhenming
 */
import java.util.Scanner;

public class Question3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and cols: ");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        char[][] board = new char[rows][cols];
        boolean valid = true;                         //end the program if the map is invalid
        System.out.println("Enter map:");
        sc.nextLine();                                //avoid empty string
        for (int i = 0; i < rows; i++) {
            String row = sc.nextLine();
            if (isValidRow(row, cols)) {              //determine validility
                for (int j = 0; j < cols; j++) {
                    board[i][j] = row.charAt(j);
                }
            } else {
                System.out.println("Invalid map");
                valid = false;
                break;
            }
        }
        
        
        if (valid) {
            System.out.println("Board:");
            displayBoard(board, rows, cols);
            if (countMines(board, rows, cols) <= 0) {
                System.out.println("No mines found.");
            } else {
                System.out.println("Total mines: " + countMines(board, rows, cols));
                System.out.println("Safe cells with no adjacent mines: " + countZeroCells(board, rows, cols));
                System.out.println("Most dangerous safe cell: row " + MostDangerous(board, rows, cols)[0] + ", column " + MostDangerous(board, rows, cols)[1] + " (" + MostDangerous(board, rows, cols)[2] + " adjacent mine(s))");
            }
        }
    }

    public static boolean isValidRow(String row, int cols) {
        if (row.length() != cols) {                  //reject the length of string which out of boundary
            return false;
        }
        for (int i = 0; i < row.length(); i++) {
            if (row.charAt(i) != '*' && row.charAt(i) != '.') {         //ensure no invalid char
                return false;
            }
        }
        return true;
    }

    public static int countAdjacent(char[][] map, int rows, int cols) {
        int adjacent = 0;
        if (map[rows][cols] != '*') {
            for (int i = 0; i < 3; i++) {                                         //3 times for surrounding (3*3)
                for (int j = 0; j < 3; j++) {
                    if (rows - 1 + i < 0 || rows - 1 + i >= map.length || cols - 1 + j < 0 || cols - 1 + j >= map[0].length) {     //avoid scan array out of boundary
                        continue;
                    }
                    if (map[rows - 1 + i][cols - 1 + j] == '*') {                 //start scan from left up corner
                        adjacent++;
                    }
                }
            }
        }
        return adjacent;
    }

    public static char[][] buildBoard(char[][] map, int rows, int cols) {
        char[][] board = new char[rows][cols];                              //create new array for save board (output)
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (map[i][j] == '*') {
                    board[i][j] = '*';
                } else {
                    board[i][j] = (char) (countAdjacent(map, i, j) + '0');
                }
            }
        }
        return board;
    }

    public static void displayBoard(char[][] board, int rows, int cols) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(buildBoard(board, rows, cols)[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static int countMines(char[][] map, int rows, int cols) {
        int totalMines = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (buildBoard(map, rows, cols)[i][j] == '*') {
                    totalMines++;
                }
            }
        }
        return totalMines;
    }

    public static int countZeroCells(char[][] board, int rows, int cols) {
        int totalZero = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (buildBoard(board, rows, cols)[i][j] == '0') {
                    totalZero++;
                }
            }
        }
        return totalZero;
    }

    public static int[] MostDangerous(char[][] map, int rows, int cols) {
        int[] dangerous = new int[3];                                 //save 3 type info into array
        int danRow = 0;
        int danCol = 0;
        char highest = '0';
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (highest < buildBoard(map, rows, cols)[i][j]) {
                    highest = buildBoard(map, rows, cols)[i][j];
                    danRow = i + 1;
                    danCol = j + 1;
                }
            }
        }
        int highestNum = (int) highest - '0';                          //change to int format
        dangerous[0] = danRow;                                         //input info
        dangerous[1] = danCol;
        dangerous[2] = highestNum;
        return dangerous;
    }
}
