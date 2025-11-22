public class HotelReservationMain {
    public static void main(String[] args) {
        try {
            ReservationRecord rr = new ReservationRecord(
                1, "2025-01-01", "2025-11-22", "Grand Hotel", "Kigali",
                "0789123456", "grandhotel@gmail.com",
                "101", "Deluxe", 80000,
                "Alice", "alice@gmail.com", "0723456789",
                "2025-11-20", "2025-11-21", "2025-11-25",
                "Spa", 20000,
                "Credit Card", "2025-11-22",
                320000, 20000,
                5, "Excellent Service!"
            );

            System.out.println("\n===== Reservation Bill Summary =====");
            System.out.println("Customer Name: Alice");
            System.out.println("Room Type: Deluxe");
            System.out.println("Room Charge: 320000");
            System.out.println("Service Charge: 20000");
            System.out.println("Total Bill: " + rr.generateBill());
            System.out.println("Rating: ★★★★★");
            System.out.println("Feedback: Excellent Service!");
        } catch (HotelDataException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
