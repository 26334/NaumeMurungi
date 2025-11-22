package 26334;

sub-package HospitalManagementSystem;

class Department extends Hospital {
    private String departmentName, departmentCode;

    public Department(int id, String createdDate, String updatedDate, String hospitalName,
                      String address, String phoneNumber, String email,
                      String departmentName, String departmentCode) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email);
        if (departmentCode.length() < 3) throw new HospitalDataException("Department Code must be ≥3 characters.");
        this.departmentName = departmentName;
        this.departmentCode = departmentCode;
    }
}