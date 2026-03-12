import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice;

        do {
            System.out.println("\n--- Telecom Billing System ---");
            System.out.print("Enter Name: ");
            String name = input.nextLine();
            
            System.out.print("Enter Phone (11 digits): ");
            String phone = input.nextLine();
            
            System.out.print("Enter Package (A, B, or C): ");
            String pkg = input.nextLine().toUpperCase();
            
            System.out.print("Enter Minutes Used: ");
            int mins = input.nextInt();
            input.nextLine(); // Clear buffer

            try {
                Customer cust = new Customer(name, phone, pkg, mins);
                double totalBill = 0;

                // Requirement 2: Billing using switch
                switch (cust.getPackageType()) {
                    case "A":
                        totalBill = 300;
                        if (cust.getMinutesUsed() > 100) {
                            totalBill += (cust.getMinutesUsed() - 100) * 2;
                        }
                        break;
                    case "B":
                        totalBill = 500;
                        if (cust.getMinutesUsed() > 250) {
                            totalBill += (cust.getMinutesUsed() - 250) * 1.5;
                        }
                        break;
                    case "C":
                        totalBill = 800; // Unlimited
                        break;
                    default:
                        System.out.println("Invalid Package Type!");
                }

                System.out.println("\n--- Invoice ---");
                System.out.println("Customer: " + cust.getName());
                System.out.println("Total Bill: Rs. " + totalBill);

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("\nDo you want to add another customer? (yes/no): ");
            choice = input.nextLine();

        } while (choice.equalsIgnoreCase("yes"));

        System.out.println("Program exited.");
        input.close();
    }
}