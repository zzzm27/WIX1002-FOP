package viva2;
import java.util.Scanner;

public class Question5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] seats = new char[5][8];
        double totalRevenue = 0.0;

        // Initialize all 40 seats to '.'
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                seats[i][j] = '.';
            }
        }

        // Main loop
        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            
            // Skip empty lines if any
            if (line.isEmpty()) {
                continue;
            }

            // Split input by one or more whitespace characters
            String[] parts = line.split("\\s+");
            String command = parts[0].toUpperCase();

            if (command.equals("EXIT")) {
                // EXIT takes no arguments
                if (parts.length != 1) {
                    System.out.println("Invalid command.");
                } else {
                    System.out.printf("Total revenue: RM%.2f%n", totalRevenue);
                    System.out.println("Goodbye.");
                    break;
                }

            } else if (command.equals("SHOW")) {
                // SHOW takes no arguments
                if (parts.length != 1) {
                    System.out.println("Invalid command.");
                } else {
                    printHall(seats);
                    System.out.println("Free seats: " + countFree(seats) + " of 40");
                }

            } else if (command.equals("BOOK")) {
                // BOOK requires exactly 1 argument: <seat>
                if (parts.length != 2) {
                    System.out.println("Invalid command.");
                    continue;
                }

                // 1. Validate and parse seat code first
                int encoded = parseSeat(parts[1]);
                if (encoded == -1) {
                    System.out.println("Invalid seat.");
                    continue;
                }

                // Unpack row and column from (row * 10 + col)
                int row = encoded / 10;
                int col = encoded % 10;

                // 2. Attempt to book seat
                if (bookSeat(seats, row, col)) {
                    double price = getPrice(row);
                    totalRevenue += price;
                    // Format seat label in uppercase (e.g., c4 -> C4)
                    String seatLabel = "" + (char) ('A' + row) + (col + 1);
                    System.out.printf("Seat %s booked. Price: RM%.2f%n", seatLabel, price);
                } else {
                    System.out.println("Seat already booked.");
                }

            } else if (command.equals("CANCEL")) {
                // CANCEL requires exactly 1 argument: <seat>
                if (parts.length != 2) {
                    System.out.println("Invalid command.");
                    continue;
                }

                // 1. Validate and parse seat code first
                int encoded = parseSeat(parts[1]);
                if (encoded == -1) {
                    System.out.println("Invalid seat.");
                    continue;
                }

                int row = encoded / 10;
                int col = encoded % 10;

                // 2. Attempt to cancel seat and refund 80%
                if (cancelSeat(seats, row, col)) {
                    double refund = getPrice(row) * 0.80;
                    totalRevenue -= refund;
                    String seatLabel = "" + (char) ('A' + row) + (col + 1);
                    System.out.printf("Seat %s cancelled. Refund: RM%.2f%n", seatLabel, refund);
                } else {
                    System.out.println("Seat is not booked.");
                }

            } else if (command.equals("GROUP")) {
                // GROUP requires exactly 2 arguments: <row> <n>
                if (parts.length != 3) {
                    System.out.println("Invalid command.");
                    continue;
                }

                // 1. Validate row letter (must be single char A-E, case-insensitive)
                String rowStr = parts[1].toUpperCase();
                if (rowStr.length() != 1 || rowStr.charAt(0) < 'A' || rowStr.charAt(0) > 'E') {
                    System.out.println("Invalid row.");
                    continue;
                }
                int row = rowStr.charAt(0) - 'A';

                // 2. Validate group size n (prompt states n is always a whole number, must be 2..8)
                int n = Integer.parseInt(parts[2]);
                if (n < 2 || n > 8) {
                    System.out.println("Invalid group size.");
                    continue;
                }

                // 3. Search for first run of n free seats from left and book them
                int startCol = bookGroup(seats, row, n);
                if (startCol == -1) {
                    System.out.println("No group seats available.");
                } else {
                    double price = n * getPrice(row);
                    totalRevenue += price;
                    char rowChar = (char) ('A' + row);
                    int firstSeatNum = startCol + 1;
                    int lastSeatNum = startCol + n;
                    System.out.printf("Booked seats %c%d-%c%d. Price: RM%.2f%n",
                            rowChar, firstSeatNum, rowChar, lastSeatNum, price);
                }

            } else {
                // Any unrecognized command keyword
                System.out.println("Invalid command.");
            }
        }

        sc.close();
    }

    static int parseSeat(String s) {
        // Must be exactly 2 characters (e.g., "C4" or "a1")
        if (s == null || s.length() != 2) {
            return -1;
        }

        // Convert first char to lowercase and validate range 'a'..'e'
        char row = Character.toLowerCase(s.charAt(0));
        if (row < 'a' || row > 'e') {
            return -1;
        }
        int rowIndex = row - 'a'; // Maps 'a'..'e' to 0..4

        // Validate second char is a digit '1'..'8'
        char number = s.charAt(1);
        if (number < '1' || number > '8') {
            return -1;
        }
        int colIndex = number - '1'; // Maps '1'..'8' to 0..7

        // Pack row and col into a single integer
        return rowIndex * 10 + colIndex;
    }

    static double getPrice(int row) {
        // Rows A (0) and B (1) = RM25.00; C (2) and D (3) = RM20.00; E (4) = RM15.00
        if (row == 0 || row == 1) {
            return 25.0;
        } else if (row == 2 || row == 3) {
            return 20.0;
        } else {
            return 15.0;
        }
    }

    static boolean bookSeat(char[][] hall, int row, int col) {
        // Return false if already booked; otherwise mark as 'X' and return true
        if (hall[row][col] == 'X') {
            return false;
        }
        hall[row][col] = 'X';
        return true;
    }

    static boolean cancelSeat(char[][] hall, int row, int col) {
        // Return false if currently free; otherwise reset to '.' and return true
        if (hall[row][col] == '.') {
            return false;
        }
        hall[row][col] = '.';
        return true;
    }

    static int bookGroup(char[][] hall, int row, int n) {
        int count = 0;

        // Scan row from left (0) to right (7) for n consecutive free seats
        for (int i = 0; i < 8; i++) {
            if (hall[row][i] == '.') {
                count++;
                // Once n consecutive free seats are found, book them all
                if (count == n) {
                    int start = i - n + 1;
                    for (int j = start; j < start + n; j++) {
                        hall[row][j] = 'X';
                    }
                    return start; // Return 0-based index of the first seat in the group
                }
            } else {
                // Reset consecutive streak if an 'X' is encountered
                count = 0;
            }
        }

        // No run of n free seats found in this row
        return -1;
    }

    static int countFree(char[][] hall) {
        int free = 0;

        // Count every '.' across all 5 rows and 8 columns
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 8; j++) {
                if (hall[i][j] == '.') {
                    free++;
                }
            }
        }

        return free;
    }

    static void printHall(char[][] hall) {
        // Print column header aligned with row letters (2 leading spaces)
        System.out.println("  1 2 3 4 5 6 7 8");

        // Print each row prefixed by its letter A..E
        for (int i = 0; i < 5; i++) {
            System.out.print((char) ('A' + i));
            for (int j = 0; j < 8; j++) {
                System.out.print(" " + hall[i][j]);
            }
            System.out.println();
        }
    }
}