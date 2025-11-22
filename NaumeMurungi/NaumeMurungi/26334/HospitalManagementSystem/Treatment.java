class Treatment extends Admission {
    protected double treatmentCost;
    private String diagnosis, treatmentGiven;

    public Treatment(int id, String createdDate, String updatedDate, String hospitalName,
                     String address, String phoneNumber, String email,
                     String departmentName, String departmentCode,
                     String doctorName, String specialization,
                     String doctorEmail, String phone,
                     String nurseName, String shift, int years,
                     String patientName, int age, String gender, String contactNumber,
                     String admissionDate, String roomNumber,
                     double roomCharges,
                     String diagnosis, String treatmentGiven, double treatmentCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode, doctorName, specialization, doctorEmail, phone,
              nurseName, shift, years, patientName, age, gender, contactNumber,
              admissionDate, roomNumber, roomCharges);
        if (treatmentCost <= 0) throw new HospitalDataException("Treatment cost > 0 required.");
        this.diagnosis = diagnosis;
        this.treatmentGiven = treatmentGiven;
        this.treatmentCost = treatmentCost;
    }
}