class Customer extends Room {
    private String customerName, customerEmail, contactNumber;

    public Customer(int id, String createdDate, String updatedDate,
                    String hotelName, String address, String phoneNumber, String email,
                    String roomNumber, String roomType, double pricePerNight,
                    String customerName, String customerEmail, String contactNumber)
            throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight);
        if (!customerEmail.matches("^[\\w.+\\-]+@gmail\\.com$"))
            throw new HotelDataException("Invalid customer email.");
        if (!contactNumber.matches("\\d{10}"))
            throw new HotelDataException("Contact number must be 10 digits.");
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.contactNumber = contactNumber;
    }
}