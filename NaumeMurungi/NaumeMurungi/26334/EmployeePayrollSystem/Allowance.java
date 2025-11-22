class Allowance extends Attendance {
    private double housingAllowance, transportAllowance;

    public Allowance(..., double housingAllowance, double transportAllowance) throws PayrollDataException {
        super(...);
        if (housingAllowance < 0 || transportAllowance < 0)
            throw new PayrollDataException("Allowances cannot be negative");

        this.housingAllowance = housingAllowance;
        this.transportAllowance = transportAllowance;
    }
}
