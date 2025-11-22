class Employee extends Manager {
    private String employeeName, designation, contactNumber;
    private int employeeId;

    public Employee(int id, String createdDate, String updatedDate,
                    String companyName, String address, String phoneNumber,
                    String email, String departmentName, String departmentCode,
                    String managerName, String managerEmail,
                    String managerPhone,
                    String employeeName, int employeeId,
                    String designation, String contactNumber)
            throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email,
                departmentName, departmentCode, managerName, managerEmail, managerPhone);

        if (employeeId <= 0) throw new PayrollDataException("Employee ID must be > 0");
        if (!contactNumber.matches("\\d{10}"))
            throw new PayrollDataException("Employee contact must be 10 digits");

        this.employeeName = employeeName;
        this.employeeId = employeeId;
        this.designation = designation;
        this.contactNumber = contactNumber;
    }
}
