class Nurse extends Doctor {
    private String nurseName, shift;
    private int yearsOfExperience;

    public Nurse(int id, String createdDate, String updatedDate, String hospitalName,
                 String address, String phoneNumber, String email,
                 String departmentName, String departmentCode,
                 String doctorName, String specialization,
                 String doctorEmail, String phone,
                 String nurseName, String shift, int years) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode, doctorName, specialization, doctorEmail, phone);
        if (!(shift.equals("Day") || shift.equals("Night")))
            throw new HospitalDataException("Shift must be Day or Night.");
        if (years < 0) throw new HospitalDataException("Experience cannot be negative.");
        this.nurseName = nurseName;
        this.shift = shift;
        this.yearsOfExperience = years;
    }
}