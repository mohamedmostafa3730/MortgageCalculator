public class MortgageCalCulator {
    private final static byte monthsInYear = 12;
    private final static byte percent = 100;

    private int principal;
    private float annualInterest;
    private int years;

    public MortgageCalCulator() {
        this(0, 0, 3);
    }

    public MortgageCalCulator(int principal) {
        this(principal, 0, 3);
    }

    public MortgageCalCulator(int principal, float annualInterest) {
        this(principal, annualInterest, 3);
    }


    public double[] getRemainingBalances() {
        var balances = new double[getNumberOfPayments()];
        for (short month = 1; month <= balances.length; month++)
            balances[month - 1 ] = calculatorBalance(month);
    return balances;
    }

    public MortgageCalCulator(int principal, float annualInterest, int years) {
        this.setPrincipal(principal);
        this.setAnnualInterest(annualInterest);
        this.setYears(years);
    }

    private void setPrincipal(int principal) {
        this.principal = principal;
    }

    private void setAnnualInterest(float annualInterest) {
        this.annualInterest = annualInterest;
    }

    private void setYears(int years) {
        this.years = years;
    }

    public int getPrincipal() {
        return this.principal;
    }

    public float getAnnualInterest() {
        return this.annualInterest;
    }

    public static int monthsInYear() {
        return monthsInYear;
    }

    public double calculatorBalance(short numberOfPaymentsMade) {
        float monthlyInterest = getMonthlyInterest();
        short numberOfPayments = getNumberOfPayments();
        return principal * (Math.pow(1 + monthlyInterest, numberOfPayments) - Math.pow(1 + monthlyInterest, numberOfPaymentsMade))
                / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1);
    }

    public double calculatorOfMortgage() {
        float monthlyInterest = getMonthlyInterest();
        short numberOfPayments = getNumberOfPayments();
        return principal * (monthlyInterest * Math.pow(1 + monthlyInterest, numberOfPayments) / (Math.pow(1 + monthlyInterest, numberOfPayments) - 1));
    }

    private short getNumberOfPayments() {
        return (short) (years * monthsInYear);
    }

    private float getMonthlyInterest() {
        return annualInterest / percent / monthsInYear;
    }


}
