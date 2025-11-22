class Teacher extends Department {
    private String teacherName, subject, teacherEmail, phone;

    public Teacher(int id, String createdDate, String updatedDate,
                   String schoolName, String address, String phoneNumber, String email,
                   String departmentName, String departmentCode,
                   String teacherName, String subject, String teacherEmail, String phone)
            throws SchoolDataException {
        super(id, createdDate, updatedDate, schoolName, address, phoneNumber, email,
              departmentName, departmentCode);
        if (subject.isEmpty()) throw new SchoolDataException("Subject cannot be empty.");
        if (!phone.matches("\\d{10}")) throw new SchoolDataException("Invalid teacher phone.");
        this.teacherName = teacherName;
        this.subject = subject;
        this.teacherEmail = teacherEmail;
        this.phone = phone;
    }
}