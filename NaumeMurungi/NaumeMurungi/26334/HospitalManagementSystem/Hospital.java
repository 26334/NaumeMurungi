class Hospital extends Entity {
    private String hospitalName, address, phoneNumber, email;

    public Hospital(int id, String createdDate, String updatedDate,
                    String hospitalName, String address,
                    String phoneNumber, String email) throws HospitalDataException {
        super(id, createdDate, updatedDate);
        if (!phoneNumber.matches("\\d{10}")) throw new HospitalDataException("Phone must be 10 digits.");
        if (!email.matches("^[\\w.+\\-]+@gmail\\.com$")) throw new HospitalDataException("Invalid email format.");
        this.hospitalName = hospitalName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}