class Hotel extends Entity {
    private String hotelName, address, phoneNumber, email;

    public Hotel(int id, String createdDate, String updatedDate,
                 String hotelName, String address,
                 String phoneNumber, String email) throws HotelDataException {
        super(id, createdDate, updatedDate);
        if (!phoneNumber.matches("\\d{10}")) throw new HotelDataException("Phone number must be 10 digits.");
        if (!email.matches("^[\\w.+\\-]+@gmail\\.com$")) throw new HotelDataException("Invalid email format.");
        this.hotelName = hotelName;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
}