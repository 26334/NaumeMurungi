class Department extends School {
    private String departmentName, departmentCode;

    public Department(int id, String createdDate, String updatedDate,
                      String schoolName, String address, String phoneNumber,
                      String email, String departmentName, String departmentCode)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email);
        if (departmentCode.length() < 3) throw new SchoolDataException("Department code must be ≥3 chars.");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
}
