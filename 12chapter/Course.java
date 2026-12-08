import java.io.Serializable;

// Enum for Course Type
enum CourseType {
    LAB, THEORY, PROJECT
}

// Course class
public class Course implements Serializable {

    private static final long serialVersionUID = 1L;

    private String name;
    private float credit;
    private CourseType type;

    public Course(String name) {
        this.name = name;
    }

    // Setter Methods
    public void setName(String name) {
        this.name = name;
    }

    public void setCredit(float credit) {
        this.credit = credit;
    }

    public void setType(CourseType type) {
        this.type = type;
    }

    // Getter Methods
    public String getName() {
        return name;
    }

    public float getCredit() {
        return credit;
    }

    public CourseType getType() {
        return type;
    }
}
