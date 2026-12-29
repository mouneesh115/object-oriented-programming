import java.util.Scanner;
public class simple_intrest{
    public static void main(String[] args) {
        Scanner Myobj = new Scanner(System.in);
        System.out.println("enter principal amount :");
        double principalamount = Myobj.nextDouble();
        System.out.println("enter time of the amount :");
        double timeamount = Myobj.nextDouble();
        System.out.println("enter rate of intrest the amount :");
        double rateofintrest = Myobj.nextDouble();
        double Simple_intrest = principalamount *  timeamount * rateofintrest/100;
        System.out.println("simple intrest :"+ Simple_intrest);
        Myobj.close();


        
    }
}
