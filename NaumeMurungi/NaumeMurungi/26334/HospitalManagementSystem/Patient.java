class Patient extends Nurse {
    private String patientName, gender, contactNumber;
    private int age;

    public Patient(int id, String createdDate, String updatedDate, String hospitalName,
                   String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String doctorName, String specialization,
                   String doctorEmail, String phone,
                   String nurseName, String shift, int years,
                   String patientName, int age,
                   String gender, String contactNumber) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode, doctorName, specialization, doctorEmail, phone,
              nurseName, shift, years);
        if (age <= 0) throw new HospitalDataException("Age must be greater than 0.");
        if (!(gender.equals("Male") || gender.equals("Female") || gender.equals("Other")))
            throw new HospitalDataException("Invalid gender.");
        this.patientName = patientName;
        this.age = age;
        this.gender = gender;
        this.contactNumber = contactNumber;
    }
}