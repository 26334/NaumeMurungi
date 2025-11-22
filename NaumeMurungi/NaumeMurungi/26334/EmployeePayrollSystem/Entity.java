class Entity {
    private int id;
    private String createdDate, updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws PayrollDataException {
        if (id <= 0) throw new PayrollDataException("ID must be greater than 0");
        if (createdDate == null || createdDate.isEmpty() || updatedDate == null || updatedDate.isEmpty())
            throw new PayrollDataException("Dates cannot be null or empty");

        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
}
