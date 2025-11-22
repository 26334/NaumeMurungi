class PayrollRecord extends Salary {

    public PayrollRecord(...) throws PayrollDataException {
        super(...);
    }

    public double calculateNetSalary() {
        grossSalary = basicSalary + housingAllowance + transportAllowance;
        netSalary = grossSalary - (taxDeduction + loanDeduction);
        return netSalary;
    }
}
