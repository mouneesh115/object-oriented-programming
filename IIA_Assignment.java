import java.util.Scanner;
public class IIA_Assignment {
    public static void main(String[] args) {
        //scanner is used to take input
        Scanner sc = new Scanner(System.in);
        //system.out.print is used to print the output
        System.out.print("Enter Hotel Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Bill Amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter Tip Percentage (%): ");
        double tip = sc.nextDouble();
        System.out.print("Enter Number of People: ");
        int n = sc.nextInt();
        //int, double is a data type
        double tipAmount = amount * tip / 100;
        double total = amount + tipAmount;
        double share = total / n;
        System.out.println("M.Mouneesh, AV.SC.U4CSE26138")
        System.out.println("======================================");
        System.out.println("DINNER RECEIPT IS");
        System.out.println("======================================");
        System.out.println("HOTEL: " + name);
        System.out.println("---------------------------------");
        System.out.println("---Bill Breakdown---");
        System.out.println("Base Bill: " + amount);
        System.out.println("Tip Amount: " + tipAmount);
        System.out.println("Grand Total: " + total);
        System.out.println("---------------------------------");
        System.out.println("---Final Split---");
        System.out.println("Number of People: " + n);
        System.out.printf("Each Person Owes: %.2f\n", share);
        System.out.println("======================================");
        sc.close();
    }
}
