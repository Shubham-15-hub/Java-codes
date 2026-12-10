import java.util.Scanner;

interface Electricity {
    double calculateBill(int units);
}

class Domestic implements Electricity {
    public double calculateBill(int units) {
        if (units <= 100)
            return units * 3;
        else if (units <= 200)
            return 100 * 3 + (units - 100) * 5;
        else
            return 100 * 3 + 100 * 5 + (units - 200) * 7;
    }
}

class Commercial implements Electricity {
    public double calculateBill(int units) {
        if (units <= 100)
            return units * 6;
        else if (units <= 200)
            return 100 * 6 + (units - 100) * 8;
        else
            return 100 * 6 + 100 * 8 + (units - 200) * 10;
    }
}

public class ElectricityBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.println("1. Domestic");
            System.out.println("2. Commercial");
            System.out.print("Enter customer type: ");
            int choice = sc.nextInt();

            System.out.print("Enter electricity units: ");
            int units = sc.nextInt();

            if (units < 0)
                throw new IllegalArgumentException("Units cannot be negative");

            Electricity e;

            if (choice == 1) {
                e = new Domestic();
            } else if (choice == 2) {
                e = new Commercial();
            } else {
                throw new IllegalArgumentException("Invalid customer type");
            }

            System.out.println("Electricity Bill: Rs. " + e.calculateBill(units));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
