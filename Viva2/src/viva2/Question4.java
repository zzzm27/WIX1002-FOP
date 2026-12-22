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

public class Question4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int numStudent = sc.nextInt();
        sc.nextLine();
        if (numStudent < 1 || numStudent > 20) {
            System.out.print("Number students must be between 1 and 20");
            return;
        }

        double[][] mark = new double[numStudent][3];                 //input data
        String[] name = new String[numStudent];
        char[] gender = new char[numStudent];
        for (int i = 0; i < numStudent; i++) {
            boolean invalid = false;
            do {
                System.out.print("Student " + (i + 1) + " name, gender, quiz, test, exam: ");
                name[i] = sc.next();                                 //read name
                gender[i] = sc.next().charAt(0);
                for (int j = 0; j < 3; j++) {
                    double score = sc.nextDouble();
                    if (score >= 0 && score <= 100) {
                        mark[i][j] = score;
                        invalid = false;
                    } else {                                          //loop until valid
                        System.out.println("Invalid marks. Please re-enter.");
                        invalid = true;
                        sc.nextLine();              //clear the cache (example: 70 110 "50", 50 will be a cache and input to String "name" caused error)
                        break;
                    }
                }
            } while (invalid);
        }

        double[] total = new double[numStudent];                      //generate total[student index]
        for (int i = 0; i < numStudent; i++) {
            total[i] = weightedTotal(mark[i][0], mark[i][1], mark[i][2]);
        }

        System.out.println("--- Gradebook ---");
        String title[] = {"Name", "Quiz", "Test", "Exam", "Total", "Grade", "Gender"};
        for (int i = 0; i < 7; i++) {
            System.out.printf("%-8s", title[i]);
        }
        System.out.println();
        for (int i = 0; i < numStudent; i++) {
            displayTable(name, mark, total, i, gender);
        }

        System.out.println("--- Class Average ---");

        for (int i = 1; i < 4; i++) {
            int highest_index = highestIndex(mark, numStudent, i - 1);
            System.out.printf("%-5s: %5.2f (highest: %-7s, %-3.1f)", title[i], columnAverage(mark, i - 1, numStudent), name[highest_index], mark[highest_index][i - 1]);
            System.out.println();
        }

        System.out.println("--- Ranking ---");
        sortDescending(name, total, numStudent);
        System.out.print("Below 40 in at least one component: ");
        if (below40(mark, numStudent)) {
            for (int i = 0; i < numStudent; i++) {
                for (int j = 0; j < 3; j++) {
                    if (mark[i][j] < 40) {
                        System.out.print(name[i] + " ");
                        break;
                    }
                }
            }
        } else {
            System.out.print("None");
        }
        
        System.out.println();
        System.out.println("--- Total Grade ---");
        char[] grade = {'A', 'B', 'C', 'D', 'F'};
        for (int i = 0; i < 5; i++) {
            int count = 0;
            count = getTotalGrade(numStudent, total, grade[i]);
            System.out.println("Total student got " + grade[i] + " = " + count);
        }
    }

    public static double weightedTotal(double quiz, double test, double exam) {
        return (quiz * 20 / 100) + (test * 30 / 100) + (exam * 50 / 100);
    }

    public static char getGrade(double total) {
        char grade = 'N';
        if (total >= 80) {
            grade = 'A';
        } else if (total >= 70) {
            grade = 'B';
        } else if (total >= 60){
            grade = 'C';
        } else if (total >= 50) {
            grade = 'D';
        } else {
            grade = 'F';
        }
        return grade;
    }

    public static double columnAverage(double[][] marks, int count, int col) {
        double average = 0;
        double total = 0;
        for (int i = 0; i < col; i++) {
            total += marks[i][count];
        }
        average = total / col;
        return average;
    }

    public static int highestIndex(double[][] marks, int count, int col) {
        double highest = marks[0][col];
        int highest_index = 0;
        for (int i = 0; i < count; i++) {
            if (highest < marks[i][col]) {
                highest = marks[i][col];
                highest_index = i;
            }
        }
        return highest_index;
    }

    public static void sortDescending(String[] names, double[] totals, int count) {      //count = number of Student
        for (int pass = 0; pass < count - 1; pass++) {            //loop until all num is sort at least once
            for (int i = 0; i < count - 1 - pass; i++) {          //-pass because the right side is the smallest, -1 because avoid out of boundary
                if (totals[i] < totals[i + 1]) {
                    double tempTotal = totals[i];
                    totals[i] = totals[i + 1];
                    totals[i + 1] = tempTotal;

                    String tempName = names[i];
                    names[i] = names[i + 1];
                    names[i + 1] = tempName;
                }
            }
        }
        for (int i = 0; i < count; i++) {
            System.out.printf("%d. %-10s%-5.2f", (i + 1), names[i], totals[i]);
            System.out.println();
        }
    }

    public static void displayTable(String[] names, double[][] marks, double[] totals, int count, char[] gender) {
        System.out.printf("%-8s%-8.2f%-8.2f%-8.2f%-8.2f%-8c%-6c", names[count], marks[count][0], marks[count][1], marks[count][2], totals[count], getGrade(totals[count]), gender[count]);
        System.out.println();
    }

    public static boolean below40(double mark[][], int numStudent) {
        for (int i = 0; i < numStudent; i++) {
            for (int j = 0; j < 3; j++) {
                if (mark[i][j] < 40) {
                    return true;
                }
            }
        }
        return false;
    }

    public static int getTotalGrade(int numStudent, double[] total, char i) {
        int count = 0;
        for (int j = 0; j < numStudent; j++) {
            switch (i) {
                case 'A':
                    if (total[j] >= 80 && total[j] < 101) {
                        count++;
                        continue;
                    }
                    continue;
                case 'B':
                    if (total[j] >= 70 && total[j] < 80) {
                        count++;
                        continue;
                    }
                    continue;
                case 'C':
                    if (total[j] >= 60 && total[j] < 70) {
                        count++;
                        continue;
                    }
                    continue;
                case 'D':
                    if (total[j] >= 50 && total[j] < 60) {
                        count++;
                        continue;
                    }
                    continue;
                case 'F':
                    if (total[j] < 50 && total[j] >= 0) {
                        count++;
                        continue;
                    }
                    continue;
            }
        }
        return count;
    }
}
