package viva1;
import java.util.Scanner;
public class Question3 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            
            String acc;
            int electricty = 0;
            double tax = 0.0;
            int billsProcessed = 0;
            double total = 0;
            String highestAcc = " ";
            double highest = 0.0;
            double energyCharge = 0.0;
            double energyChargeAT = 0.0;
            String category = " ";

            // Main program
            mainProgram:
            while(true) {
                // Input account number
                while (true) {

                    // Input account number
                    System.out.print("Enter account number (or EXIT to stop) : ");
                    acc = sc.nextLine();
                    // Check if it is exit
                    if (acc.equalsIgnoreCase("exit")){
                        System.out.println("Exit success.");
                        break mainProgram;
                    }                    
                    // Normalize account number
                    String cleanedAcc = acc.replaceAll("[- ]", "").toUpperCase();;
                    // Validation
                    if (!cleanedAcc.matches("^[RIC]\\d{8}$")) {
                        System.out.println("Invalid account number. Account skipped.");
                        continue;
                    }
                    // Format correctly after validation passes
                    acc = cleanedAcc.substring(0,1) + cleanedAcc.substring(1);
                    break;
                } 

                // Input electricity usage
                while(true) {
                    System.out.print("Enter electricity usage (kWh) : ");
                    if (sc.hasNextInt()) {
                        electricty = sc.nextInt();
                        sc.nextLine(); // Clear the newline after the valid integer

                        // Validation
                        if (electricty < 0) {
                            System.out.println("Invalid input. Type again.");
                            continue;
                        } else break;
                    } else {
                        System.out.println("Not an integer. Type again.");
                        sc.next(); 
                        continue;
                    }
                }

                // Residential
                if (acc.startsWith("R")) {
                    //Calculate energyCharge
                    if (electricty <= 200) {
                        energyCharge = electricty * 0.218;
                    } else if (electricty <= 300) {
                        energyCharge = (200 * 0.218) + ((electricty - 200) * 0.334);
                    } else if (electricty <= 600) {
                        energyCharge = (200 * 0.218) + (100 * 0.334) + ((electricty - 300) * 0.516);
                    } else {
                        energyCharge = (200 * 0.218) + (100 * 0.334) + (300 * 0.516) + ((electricty - 600) * 0.546);
                    }

                    if (energyCharge < 3.00) {
                        energyCharge = 3.00;
                    }

                    // Impose tax
                    if (electricty > 600){
                        tax = energyCharge * 0.08;
                        energyChargeAT = energyCharge * 1.08;
                    } else {
                        energyChargeAT = energyCharge;
                    }

                    // Update category
                    category = "Residential";
                }

                // Industrial
                if (acc.startsWith("I")) {
                    energyCharge = electricty * 0.380;
                    if (energyCharge < 600 ){
                        energyCharge = 600.00;
                    }

                    // Impose tax
                    tax = energyCharge * 0.08;
                    energyChargeAT = energyCharge * 1.08;

                    // Update category
                    category = "Industrial";
                }
                
                // Commercial
                if (acc.startsWith("C")) {
                    energyCharge = electricty * 0.435;

                    // Impose tax
                    tax = energyCharge * 0.08;
                    energyChargeAT = energyCharge * 1.08;
                    
                    // Update category
                    category = "Commercial";
                }

                // Check if new highest
                if (highest == 0.0 || energyChargeAT > highest ) {
                    highest = energyChargeAT;
                    highestAcc = acc;
                }
                // Update total and bills
                total += energyChargeAT;
                billsProcessed++;
                
                // Print result 
                System.out.println("Bill Summary");
                System.out.println("Account Number: "+acc);
                System.out.println("Category: "+category);
                System.out.println("Usage: "+electricty+" kWh");
                System.out.printf("Energy Charge: RM %.2f%n", energyCharge);
                System.out.printf("Service Tax (8%%) : RM %.2f%n", tax);
                System.out.printf("Total Bill: RM %.2f%n", energyChargeAT);
            }
            // Print exit result
            System.out.println("Bills processed: "+billsProcessed);
            System.out.printf("Total amount billed: RM %.2f%n", total);
            System.out.println("Highest bill: "+highest+" ("+highestAcc+")");

        }
    }
}
