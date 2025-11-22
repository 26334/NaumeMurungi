class Exam extends Course {
    protected int maxMarks;
    private String examName, examDate;

    public Exam(int id, String createdDate, String updatedDate,
                String schoolName, String address, String phoneNumber, String email,
                String departmentName, String departmentCode,
                String teacherName, String subject, String teacherEmail, String phone,
                String studentName, int rollNumber, String grade, String contactNumber,
                String courseName, String courseCode, int creditHours,
                String examName, int maxMarks, String examDate)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode, teacherName, subject, teacherEmail, phone,
              studentName, rollNumber, grade, contactNumber,
              courseName, courseCode, creditHours);
        if (maxMarks <= 0) throw new SchoolDataException("Max marks must be > 0.");
        if (examDate.isEmpty()) throw new SchoolDataException("Exam date cannot be empty.");
        this.examName = examName;
        this.maxMarks = maxMarks;
        this.examDate = examDate;
    }
}