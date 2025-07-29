import java.text.NumberFormat;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int principal = 0;
        float annualInterest = 0;
        byte years = 0;

        principal = (int) readNumber("Principal ($1K-$1M): ", 1_000, 1_000_000);
        annualInterest = (float) readNumber("Annual Interest Rate: ", 1, 30);
        years = (byte) readNumber("Period (Years): ", 1, 30);

        double mortgage = calculatorOfMortgage(principal, annualInterest, years);
        String mortgageFormatted = NumberFormat.getCurrencyInstance().format(mortgage);
        System.out.println("Mortgage => " + mortgageFormatted);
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

    public static double calculatorOfMortgage(int principal, float annualInterest, byte years) {
        final byte monthsInYear = 12;
        final byte percent = 100;
        float monthlyInterest = annualInterest / percent / monthsInYear;
        short numberOfPayments = (short) (years * monthsInYear);
        return principal * (monthlyInterest * Math.pow(1 + monthlyInterest, numberOfPayments) / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1));
    }

}