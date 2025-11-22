class Bill extends Treatment {
    protected double doctorFee, medicineCost, totalBill;

    public Bill(int id, String createdDate, String updatedDate, String hospitalName,
                String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String doctorName, String specialization,
                String doctorEmail, String phone,
                String nurseName, String shift, int years,
                String patientName, int age, String gender, String contactNumber,
                String admissionDate, String roomNumber,
                double roomCharges,
                String diagnosis, String treatmentGiven, double treatmentCost,
                double doctorFee, double medicineCost) throws HospitalDataException {
        super(id, createdDate, updatedDate, hospitalName, address, phoneNumber, email,
              departmentName, departmentCode, doctorName, specialization, doctorEmail, phone,
              nurseName, shift, years, patientName, age, gender, contactNumber,
              admissionDate, roomNumber, roomCharges,
              diagnosis, treatmentGiven, treatmentCost);
        if (doctorFee <= 0 || medicineCost <= 0) throw new HospitalDataException("Bill fees must be > 0");
        this.doctorFee = doctorFee;
        this.medicineCost = medicineCost;
    }
}