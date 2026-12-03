package viva1;
import java.util.Scanner;
public class Question4 {
    public static void main(String[] args) {
        try(Scanner sc = new Scanner(System.in)){

        //Variables
        double foodLeft = 400.0;
        double fuelLeft = 30.0;
        boolean reachability = false;
        String[] centre = {"Kampung Baru Hall","Sri Muda School","Masjid Al-Hidayah","Taman Melati Hall"};
        String[] served = {"","","",""};
        int[] families = {60, 80, 40, 50};
        double[] kg = {3.0, 2.5, 4.0, 3.5};
        int[] distance = {12, 25, 8, 30};

        int totalFamiliesServed = 0;
        double totalFoodDelivered = 0.0;
        double totalFuelUsed = 0.0;


        // Main program
        mainProgram:
        while(true) {

            //Reset reachability
            reachability = false;

            // Check reachability at the start of the turn
            for (int i = 0 ; i < served.length ; i++) {
                if (served[i].isEmpty()) {
                    double requiredFuel = distance[i] * 0.5;
                    if (requiredFuel < fuelLeft) {
                        reachability = true;
                    }
                }
            }
            if (reachability == false) {
                System.out.println("No remaining centre can be reached with the fuel left.");
                break mainProgram;
            }

            //Print main menu
            System.out.println("===== Flood Relief Van Dispatcher =====");
            System.out.println("Food Left: " + foodLeft + " kg | Fuel left : " + fuelLeft + " L");
            System.out.println("1. Kampung Baru Hall (60 families, 3.0 kg/family, 12 km) " + (served[0].equals("SERVED") ? "[SERVED]" : ""));
            System.out.println("2. Sri Muda School (80 families, 2.5 kg/family, 25 km) " + (served[1].equals("SERVED") ? "[SERVED]" : ""));
            System.out.println("3. Masjid Al-Hidayah (40 families, 4.0 kg/family, 8 km) " + (served[2].equals("SERVED") ? "[SERVED]" : ""));
            System.out.println("4. Taman Melati Hall (50 families, 3.5 kg/family, 30 km) " + (served[3].equals("SERVED") ? "[SERVED]" : ""));
            System.out.println("0. End dispatch");

            int selection;
            int index;
            double fuelUsed = 0.0; 
            
            // Select centre
            while (true) {
                System.out.print("Select a centre (0-4): ");
                
                // 1. Not an integer
                if (!sc.hasNextInt()) {
                    System.out.println("Error: Please enter an integer from 0 to 4.");
                    sc.next(); // Clear invalid token
                    continue;
                }
                selection = sc.nextInt();
                index = selection - 1;

                // 2. Exit selection 
                if (selection == 0) {
                    System.out.println("Dispatch ended by user.");
                    break mainProgram;
                }

                // 3. Outside 0-4 
                if (selection < 0 || selection > 4) {
                    System.out.println("Error: Invalid centre selection.");
                    continue;
                }

                // 4. Already served 
                if (served[index].equals("SERVED")) {
                    System.out.println("Error: This centre has already been served.");
                    continue;
                }

                fuelUsed = distance[index] * 0.5;

                // 5. Not enough fuel 
                if (fuelLeft < fuelUsed) {
                    System.out.println("Error: Not enough fuel to reach " + centre[index] + " (needs " + fuelUsed + " L).");
                    continue;
                }

                // If everything is valid
                break;
            }

            // Enter number of families
            int numFam = 0;
            while(true) {
                System.out.print("Enter number of families to serve (1 - " + families[index] + "): ");
                
                // Check for integer
                if (!sc.hasNextInt()) {
                    System.out.println("Error: Enter a whole number.");
                    sc.next();
                    continue;
                }
                numFam = sc.nextInt();
                
                // Check if inside range
                if (numFam < 1 || numFam > families[index]) {
                    System.out.println("Error: Number of families is out of range.");
                    continue;
                }
                break;
            }

            // Food & Fuel
            double foodRequired = numFam * kg[index];
            double foodDelivered = 0.0;
            int familiesServed = numFam;
            boolean foodRanOut = false;

            if (foodLeft >= foodRequired) {
                // Enough food
                foodDelivered = foodRequired;
                foodLeft -= foodDelivered;
            } else {
                // Not enough food
                familiesServed = (int) (foodLeft / kg[index]);
                foodDelivered = familiesServed * kg[index];
                foodLeft -= foodDelivered;
                foodRanOut = true;
            }

            // Deduct fuel and mark as served
            fuelLeft -= fuelUsed;
            served[index] = "SERVED";

            // Update totals
            totalFamiliesServed += familiesServed;
            totalFoodDelivered += foodDelivered;
            totalFuelUsed += fuelUsed;

            // Print Delivery Summary 
            System.out.println("\n--- Delivery Summary ---");
            System.out.println("Centre: " + centre[index]);
            System.out.println("Food Required: " + foodRequired + " kg");
            System.out.println("Food Delivered: " + foodDelivered + " kg");
            System.out.println("Fuel Used: " + fuelUsed + " L (round trip " + (distance[index] * 2) + " km)");
            
            if (foodRanOut) {
                System.out.println("Food Ran Out! Only " + familiesServed + " of " + numFam + " families served.");
                System.out.println("----------------------------------------");
                break mainProgram; // End session immediately if food runs out 
            }
            System.out.println("----------------------------------------\n");

            // Check if all centres have been served
            boolean allServed = true;
            for (String s : served) {
                if (s.isEmpty()) {
                    allServed = false;
                    break;
                }
            }
            if (allServed) {
                System.out.println("All centres have been served!");
                break mainProgram;
            }
        }

        // Final Report Section
        System.out.println("\n===== Dispatch Report =====");
        System.out.println("Families Served: " + totalFamiliesServed);
        System.out.println("Food Delivered: " + totalFoodDelivered + " kg");
        System.out.println("Fuel Used: " + totalFuelUsed + " L");
        System.out.println("Food Left: " + foodLeft + " kg | Fuel Left: " + fuelLeft + " L");
        }
    }
}