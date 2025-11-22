public class Main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            try {
                System.out.print("Enter Admission Date: ");
                String admissionDate = sc.nextLine();

                HospitalRecord hr = new HospitalRecord(
                        1, "2025-11-01", "2025-11-22", "City Hospital", "Kigali",
                        "0788888888", "cityhospital@gmail.com",
                        "Cardiology", "CAR123", "Dr. John", "Cardiologist",
                        "drjohn@gmail.com", "0788123456",
                        "Nurse Mary", "Day", 5,
                        "Patient Alex", 30, "Male", "0788456123",
                        admissionDate, "Room-10",
                        50000, "Heart Issue", "Medication", 60000,
                        30000, 20000
                );

                double finalBill = hr.generateBill();

                System.out.println("\n======= Hospital Bill =======");
                System.out.println("Patient Name: Patient Alex");
                System.out.println("Doctor: Dr. John (Cardiology)");
                System.out.println("Room Charges: 50000");
                System.out.println("Treatment Cost: 60000");
                System.out.println("Doctor Fee: 30000");
                System.out.println("Medicine Cost: 20000");
                System.out.println("Total Final Bill: " + finalBill);
            } catch (HospitalDataException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
