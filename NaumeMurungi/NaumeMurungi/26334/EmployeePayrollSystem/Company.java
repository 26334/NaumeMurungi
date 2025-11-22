class Company extends Entity {
    private String companyName, address, phoneNumber, email;

    public Company(int id, String createdDate, String updatedDate,
                   String companyName, String address,
                   String phoneNumber, String email) throws PayrollDataException {
        super(id, createdDate, updatedDate);

        if (!phoneNumber.matches("\\d{10}"))
            throw new PayrollDataException("Phone must be 10 digits");
        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$"))
            throw new PayrollDataException("Invalid email format");

        this.companyName = companyName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}
