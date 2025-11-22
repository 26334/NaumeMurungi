class Salary extends Deduction {
    protected double basicSalary, grossSalary, netSalary;

    public Salary(..., double basicSalary) throws PayrollDataException {
        super(...);
        if (basicSalary <= 0) throw new PayrollDataException("Basic salary must be > 0");
        this.basicSalary = basicSalary;
    }
}
