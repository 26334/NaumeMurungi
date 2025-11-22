class Manager extends Department {
    private String managerName, managerEmail, phone;

    public Manager(int id, String createdDate, String updatedDate,
                   String companyName, String address,
                   String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String managerName, String managerEmail,
                   String phone) throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phoneNumber, email, departmentName, departmentCode);

        if (!managerEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$") || !phone.matches("\\d{10}"))
            throw new PayrollDataException("Invalid manager email or phone");

        this.managerName = managerName;
        this.managerEmail = managerEmail;
        this.phone = phone;
    }
}
