class School extends Entity {
    private String schoolName, address, phoneNumber, email;

    public School(int id, String createdDate, String updatedDate,
                  String schoolName, String address,
                  String phoneNumber, String email) throws SchoolDataException {
        super(id, createdDate, updatedDate);
        if (!phoneNumber.matches("\\d{10}")) throw new SchoolDataException("Phone must be 10 digits.");
        if (!email.matches("^[\\w.+\\-]+@gmail\\.com$")) throw new SchoolDataException("Invalid email format.");
        this.schoolName = schoolName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}