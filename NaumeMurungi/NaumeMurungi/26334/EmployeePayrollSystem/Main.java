public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Employee Name: ");
            String employeeName = sc.nextLine();

            System.out.print("Enter Basic Salary: ");
            double basicSalary = sc.nextDouble();

            PayrollRecord record = new PayrollRecord(
                    1, "01-01-2025", "02-01-2025",
                    "ABC Ltd", "Kigali", "0789123456", "info@abc.com",
                    "IT", "IT01",
                    "John Doe", "manager@abc.com", "0788888888",
                    employeeName, 1001, "Developer", "0789999999",
                    30, 28, 2,
                    50000, 20000,
                    15000, 5000,
                    basicSalary
            );

            System.out.println("\nNet Salary: " + record.calculateNetSalary());

        } catch (PayrollDataException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
