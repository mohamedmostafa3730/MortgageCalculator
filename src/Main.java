import java.text.NumberFormat;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    final static byte monthsInYear = 12;
    final static byte percent = 100;

    public static void main(String[] args) {
        int principal = (int) readNumber("Principal ($1K-$1M): ", 1_000, 1_000_000);
        float annualInterest = (float) readNumber("Annual Interest Rate: ", 1, 30);
        byte years = (byte) readNumber("Period (Years): ", 1, 30);
        String mortgageFormatted = printMortgage(principal, annualInterest, years);
        printPaymentSchedule(mortgageFormatted, years, principal, annualInterest);
    }

    private static String printMortgage(int principal, float annualInterest, byte years) {
        double mortgage = calculatorOfMortgage(principal, annualInterest, years);
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        System.out.println("Mortgage");
        System.out.println("==========");
        return mortgageFormatted;
    }

    private static void printPaymentSchedule(String mortgageFormatted, byte years, int principal, float annualInterest) {
        System.out.println("Monthly Payments: " + mortgageFormatted);
        System.out.println("Payment schedule");
        System.out.println("________________");
        for (short month = 1; month <= years * monthsInYear ; month++){
            double balance = calculatorBalance(principal, annualInterest, years,month);
            System.out.println(NumberFormat.getCurrencyInstance().format(balance));
        }
    }

    public static double readNumber(String prompt, int min, int max) {
        Scanner scanner = new Scanner(System.in);
        double value;
        while (true) {
            System.out.print(prompt);
            value = scanner.nextInt();
            if (value >= min && value <= max)
                break;
            System.out.println("Enter Value Between " + min + " to " + max);
        }
        return value;
    }

    public static double calculatorBalance(int principal, float annualInterest, byte years, short numberOfPaymentsMade){
        float monthlyInterest = annualInterest / percent / monthsInYear;
        short numberOfPayments = (short) (years * monthsInYear);
        return principal * (Math.pow(1+monthlyInterest,numberOfPayments) - Math.pow(1+monthlyInterest,numberOfPaymentsMade))
                /(Math.pow(1+monthlyInterest,numberOfPayments) - 1);
    }

    public static double calculatorOfMortgage(int principal, float annualInterest, byte years) {
        float monthlyInterest = annualInterest / percent / monthsInYear;
        short numberOfPayments = (short) (years * monthsInYear);
        return principal * (monthlyInterest * Math.pow(1 + monthlyInterest, numberOfPayments) / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1));
    }

}