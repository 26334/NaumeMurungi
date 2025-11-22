class Department extends Company {
    private String departmentName, departmentCode;

    public Department(int id, String createdDate, String updatedDate,
                      String companyName, String address, String phone,
                      String email, String departmentName,
                      String departmentCode) throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, phone, email);

        if (!departmentCode.matches("[A-Za-z0-9]{3,}"))
            throw new PayrollDataException("Department code must be alphanumeric and at least 3 characters");

        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
}
