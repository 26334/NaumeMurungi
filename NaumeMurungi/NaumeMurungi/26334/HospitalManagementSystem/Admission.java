class Admission extends Patient {
    protected double roomCharges;
    private String admissionDate, roomNumber;

    public Admission(int id, String createdDate, String updatedDate, String hospitalName,
                     String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization,
                     String doctorEmail, String phone,
                     String nurseName, String shift, int years,
                     String patientName, int age,
                     String gender, String contactNumber,
                     String admissionDate, String roomNumber,
                     double roomCharges) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode, doctorName, specialization, doctorEmail, phone,
              nurseName, shift, years, patientName, age, gender, contactNumber);
        if (roomCharges <= 0) throw new HospitalDataException("Invalid room charge.");
        this.admissionDate = admissionDate;
        this.roomNumber = roomNumber;
        this.roomCharges = roomCharges;
    }
}