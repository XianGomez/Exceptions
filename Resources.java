import java.text.DecimalFormat;
import java.util.Scanner;

public class Resources {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        try {
            System.out.println("Enter the loan amount: ");
            double principle = sc.nextDouble();
            System.out.println("Enter the interest rate: ");
            double rate = sc.nextDouble();
            System.out.println("Enter the loan tearm (in years): ");
            double years = sc.nextInt();

            double interest = principle*rate*years;
            double total = principle + interest;
            double payment = total/years/12;

            DecimalFormat df = new DecimalFormat ("0.##");
            System.out.println("Monthly payment: $" + 
                df.format(payment));
        } catch (Exception exc) {
            System.out.println(exc);
        } finally {
            sc.close();
        }


    }
}
