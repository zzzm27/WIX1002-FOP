/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package viva1;

 import java.util.Scanner;

public class Question6{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter flight commands: ");
        String cmd = sc.nextLine().trim();

        // 1. Validation (Allows digits 1 through 9)
        if (cmd.isEmpty() || Character.isDigit(cmd.charAt(0))) {
            System.out.println("Invalid Command String");
            return;
        }

        for (int i = 0; i < cmd.length(); i++) {
            char ch = cmd.charAt(i);
            if ("UDLRudlr".indexOf(ch) != -1) {
                continue;
            } else if (Character.isDigit(ch)) {
                if (ch < '1' || ch > '9' || Character.isDigit(cmd.charAt(i - 1))) {
                    System.out.println("Invalid Command String");
                    return;
                }
            } else {
                System.out.println("Invalid Command String");
                return;
            }
        }

        // 2. Simulation
        int xA = 0, yA = 0;
        int xB = 0, yB = 0;
        int totalSteps = 0, blockedMoves = 0, collisions = 0, nearMisses = 0, maxSep = 0;

        for (int i = 0; i < cmd.length(); i++) {
            char move = cmd.charAt(i);
            int repeat = 1;

            if (i + 1 < cmd.length() && Character.isDigit(cmd.charAt(i + 1))) {
                repeat = cmd.charAt(i + 1) - '0';
                i++; // Skip the digit on the next iteration
            }

            for (int step = 0; step < repeat; step++) {
                totalSteps++;
                int nextXA = xA, nextYA = yA;
                int nextXB = xB, nextYB = yB;

                switch (move) {
                    case 'U': nextYA++; break;
                    case 'D': nextYA--; break;
                    case 'L': nextXA--; break;
                    case 'R': nextXA++; break;
                    case 'u': nextYB++; break;
                    case 'd': nextYB--; break;
                    case 'l': nextXB--; break;
                    case 'r': nextXB++; break;
                }

                // Boundary check (-3 to 3)
                if (nextXA < -3 || nextXA > 3 || nextYA < -3 || nextYA > 3 ||
                    nextXB < -3 || nextXB > 3 || nextYB < -3 || nextYB > 3) {
                    blockedMoves++;
                } else {
                    xA = nextXA;
                    yA = nextYA;
                    xB = nextXB;
                    yB = nextYB;
                }

                // Post-step comparisons
                int dx = Math.abs(xA - xB);
                int dy = Math.abs(yA - yB);

                if (dx == 0 && dy == 0) {
                    collisions++;
                } else if (dx <= 1 && dy <= 1) {
                    nearMisses++;
                }

                int sep = dx + dy;
                if (sep > maxSep) {
                    maxSep = sep;
                }
            }
        }

        // 3. Shortest Route Construction
        String routeA = buildRoute(xA, yA, true);
        String routeB = buildRoute(xB, yB, false);

        // 4. Output
        System.out.println("Total Steps: " + totalSteps);
        System.out.println("Blocked Moves: " + blockedMoves);
        System.out.println("Collisions: " + collisions);
        System.out.println("Near Misses: " + nearMisses);
        System.out.println("Maximum Separation: " + maxSep);
        System.out.println("Drone A Final: (" + xA + "," + yA + ") Route: " + routeA);
        System.out.println("Drone B Final: (" + xB + "," + yB + ") Route: " + routeB);
        sc.close();
    }

    private static String buildRoute(int x, int y, boolean isUpper) {
        if (x == 0 && y == 0) {
            return "HOME";
        }
        StringBuilder sb = new StringBuilder();
        char right = isUpper ? 'R' : 'r';
        char left = isUpper ? 'L' : 'l';
        char up = isUpper ? 'U' : 'u';
        char down = isUpper ? 'D' : 'd';

        for (int i = 0; i < Math.abs(x); i++) {
            sb.append(x > 0 ? right : left);
        }
        for (int i = 0; i < Math.abs(y); i++) {
            sb.append(y > 0 ? up : down);
        }
        return sb.toString();
    }
}