class Payment extends Service {
    protected String paymentMethod, paymentDate;

    public Payment(int id, String createdDate, String updatedDate,
                   String hotelName, String address, String phoneNumber, String email,
                   String roomNumber, String roomType, double pricePerNight,
                   String customerName, String customerEmail, String contactNumber,
                   String bookingDate, String checkInDate, String checkOutDate,
                   String serviceName, double serviceCost,
                   String paymentMethod, String paymentDate)
            throws HotelDataException {
        super(id, createdDate, updatedDate, hotelName, address, phoneNumber, email,
              roomNumber, roomType, pricePerNight,
              customerName, customerEmail, contactNumber,
              bookingDate, checkInDate, checkOutDate,
              serviceName, serviceCost);
        if (paymentMethod.isEmpty() || paymentDate.isEmpty())
            throw new HotelDataException("Payment method/date cannot be empty.");
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }
}