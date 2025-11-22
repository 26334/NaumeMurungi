class Doctor extends Department {
    private String doctorName, specialization, doctorEmail, phone;

    public Doctor(int id, String createdDate, String updatedDate, String hospitalName,
                  String address, String phoneNumber, String email,
                  String departmentName, String departmentCode,
                  String doctorName, String specialization,
                  String doctorEmail, String phone) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode);
        if (specialization.isEmpty()) throw new HospitalDataException("Specialization cannot be empty.");
        if (!phone.matches("\\d{10}")) throw new HospitalDataException("Invalid Doctor phone format.");
        this.doctorName = doctorName;
        this.specialization = specialization;
        this.doctorEmail = doctorEmail;
        this.phone = phone;
    }
}