System.out.println("MOUNEESH");

import java.util.Scanner;
class AreaPerameter {
        public static void main(String args[])
    {
        Scanner Myobj =new Scanner(System.in);
        System.out.println("Enter Length and Bredth");
        System.out.println("Enter Length: ");
        double Length = Myobj.nextDouble();
        System.out.println("Enter Bredth: ");
        double Bredth = Myobj.nextDouble();
        double area = Length * Bredth;
        double perimeter = 2*(Length + Bredth);
        System.out.println("Area of rectangle : " + area);
        System.out.println("perimeter of the rectangle :" + perimeter);
        Myobj.close();
    }
}
