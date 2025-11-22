import java.util.*;

class Entity {
    private int id;
    private String createdDate, updatedDate;

    public Entity(int id, String createdDate, String updatedDate) throws SchoolDataException {
        if (id <= 0) throw new SchoolDataException("ID must be greater than 0.");
        if (createdDate == null || updatedDate == null || createdDate.isEmpty() || updatedDate.isEmpty())
            throw new SchoolDataException("Dates must not be empty.");
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
    }
}