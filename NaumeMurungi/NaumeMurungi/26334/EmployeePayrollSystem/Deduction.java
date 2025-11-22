class Deduction extends Allowance {
    private double taxDeduction, loanDeduction;

    public Deduction(..., double taxDeduction, double loanDeduction) throws PayrollDataException {
        super(...);
        if (taxDeduction < 0 || loanDeduction < 0)
            throw new PayrollDataException("Deductions cannot be negative");

        this.taxDeduction = taxDeduction;
        this.loanDeduction = loanDeduction;
    }
}
