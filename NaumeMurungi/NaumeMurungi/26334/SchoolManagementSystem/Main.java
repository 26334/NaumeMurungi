package 26334;

sub-package School;

public class Main {
    public static void main(String[] args) {
        try {
            StudentRecord sr = new StudentRecord(
                1, "2025-01-01", "2025-11-22", "Golden High School", "Kigali",
                "0789123456", "goldenschool@gmail.com",
                "Science", "SCI101",
                "Mr. Robert", "Physics", "robert@gmail.com", "0789456123",
                "Alice", 12, "A", "0723456789",
                "Physics", "PHY101", 3,
                "Term Exam", 100, "2025-10-10",
                85, "Excellent",
                150000, 20000
            );

            System.out.println("\n===== Student Performance Report =====");
            System.out.println("Student Name: Alice");
            System.out.println("Course: Physics (PHY101)");
            System.out.println("Exam: Term Exam");
            System.out.println("Marks: 85 / 100");
            System.out.println("Average Percentage: " + sr.calculateAverageMarks() + "%");
            System.out.println("Tuition Fee: 150000");
            System.out.println("Exam Fee: 20000");
            System.out.println("Total Fee: " + (150000 + 20000));
        } catch (SchoolDataException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
