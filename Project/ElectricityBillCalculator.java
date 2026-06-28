import java.util.Scanner;

public class ElectricityBillCalculator {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {

            System.out.println("\n===== ELECTRICITY BILL SYSTEM =====");
            System.out.println("1. Generate Bill");
            System.out.println("2. Exit");
            System.out.print("Enter Choice : ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    generateBill();
                    break;

                case 2:
                    System.out.println("Thank You...");
                    break;

                default:
                    System.out.println("Invalid Choice");

            }

        } while (choice != 2);

    }

    public static void generateBill() {

    sc.nextLine(); // Buffer clear

    System.out.print("Enter Consumer Name : ");
    String name = sc.nextLine();

    System.out.print("Enter Consumer ID : ");
    int consumerId = sc.nextInt();

    System.out.print("Enter Previous Meter Reading : ");
    int previousReading = sc.nextInt();

    System.out.print("Enter Current Meter Reading : ");
    int currentReading = sc.nextInt();

    int units = currentReading - previousReading;

    if (units < 0) {
        System.out.println("Invalid Meter Reading!");
        return;
    }

    double bill;

    if (units <= 100) {
        bill = units * 3;
    }
    else if (units <= 200) {
        bill = (100 * 3) + ((units - 100) * 5);
    }
    else if (units <= 300) {
        bill = (100 * 3) + (100 * 5) + ((units - 200) * 7);
    }
    else {
        bill = (100 * 3) + (100 * 5) + (100 * 7) + ((units - 300) * 10);
    }

    bill += 100; // Fixed Charge

    System.out.println("\n========== ELECTRICITY BILL ==========");
    System.out.println("Consumer Name : " + name);
    System.out.println("Consumer ID   : " + consumerId);
    System.out.println("Units Used    : " + units);
    System.out.println("Fixed Charge  : ₹100");
    System.out.println("Total Bill    : ₹" + bill);
    System.out.println("======================================");
   }
}