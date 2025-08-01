import com.sun.tools.javac.Main;

import java.text.NumberFormat;

public class MortgageReport {
    private final NumberFormat currencyInstance;
    private MortgageCalCulator calculator;

    public MortgageReport(MortgageCalCulator calculator) {
        this.calculator = calculator;
        currencyInstance = NumberFormat.getCurrencyInstance();
    }

    public void printMortgage() {
        double mortgage = calculator.calculatorOfMortgage();
        String mortgageFormate = currencyInstance.format(mortgage);
        System.out.println();
        System.out.println("Mortgage");
        System.out.println("========");
        System.out.println("Monthly Payments" + mortgageFormate);
    }

    public void printPaymentSchedule() {
        System.out.println();
        System.out.println("Payment Schedule");
        System.out.println("================");
        for (double balance : calculator.getRemainingBalances())
            System.out.println(currencyInstance.format(balance));
    }
}

