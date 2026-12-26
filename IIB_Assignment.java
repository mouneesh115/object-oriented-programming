import java.util.Scanner;
public class IIB_Assignment {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);
        // Input student details
        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();
        //string name gives the full name of the student
        System.out.print("Enter Roll Number(AV.SC.U4CSE26XXX): ");
        int roll = sc.nextInt();
        // Input marks of 3 subjects (out of 100)
        System.out.print("Enter Math Marks (out of 100): ");
        double math = sc.nextDouble();
        System.out.print("Enter Physics Marks (out of 100): ");
        double phy = sc.nextDouble();
        System.out.print("Enter Computer Marks (out of 100): ");
        double comp = sc.nextDouble();
        // Calculating total marks and percent
        double total = math + phy + comp;
        double percentage = (total / 300) * 100 ;
        // Determining Pass/Fail
        boolean status;
        if (math >= 35 && phy >= 35 && comp >= 35){
            status = true;
        }
        else {
            status = false;
        }
    }
}
import java.util.Scanner;

public class IIB_Assignment {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner sc = new Scanner(System.in);

        // Input student details
        System.out.print("Enter Full Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Roll Number(AV.SC.U4CSE26XXX): ");
        int roll = sc.nextInt();

        // Input marks of 3 subjects (out of 100)
        System.out.print("Enter Math Marks (out of 100): ");
        double math = sc.nextDouble();
        System.out.print("Enter Physics Marks (out of 100): ");
        double phy = sc.nextDouble();
        System.out.print("Enter Computer Marks (out of 100): ");
        double comp = sc.nextDouble();

        // Calculating total marks and percent
        double total = math + phy + comp;
        double percentage = (total / 300) * 100 ;

        // Determining Pass/Fail
        boolean status;
        if (math >= 35 && phy >= 35 && comp >= 35){
            status = true;
        }
        else {
            status = false;
        }
    }
}

