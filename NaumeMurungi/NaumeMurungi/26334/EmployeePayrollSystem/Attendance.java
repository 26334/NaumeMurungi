class Attendance extends Employee {
    private int totalDays, presentDays, leaveDays;

    public Attendance(int id, String createdDate, String updatedDate,
                      String companyName, String address,
                      String companyPhone, String email,
                      String departmentName, String departmentCode,
                      String managerName, String managerEmail,
                      String managerPhone,
                      String employeeName, int employeeId,
                      String designation, String contactNumber,
                      int totalDays, int presentDays, int leaveDays)
            throws PayrollDataException {
        super(id, createdDate, updatedDate, companyName, address, companyPhone, email,
                departmentName, departmentCode, managerName, managerEmail, managerPhone,
                employeeName, employeeId, designation, contactNumber);

        if (presentDays > totalDays)
            throw new PayrollDataException("Present days cannot exceed total days");

        this.totalDays = totalDays;
        this.presentDays = presentDays;
        this.leaveDays = leaveDays;
    }
}
