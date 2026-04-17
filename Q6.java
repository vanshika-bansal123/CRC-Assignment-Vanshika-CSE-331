import java.util.Scanner;

public class Q6 {
      public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Enter Principal amount: ");
        double P = sc.nextDouble();

        System.out.print("Enter Rate of interest: ");
        double R = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double T = sc.nextDouble();

        // Simple Interest
        double SI = (P * R * T) / 100;

        // Compound Interest
        double CI = P * Math.pow((1 + R / 100), T) - P;

        // Output
        System.out.println("Simple Interest = " + SI);
        System.out.println("Compound Interest = " + CI);
        sc.close();
      }
}
