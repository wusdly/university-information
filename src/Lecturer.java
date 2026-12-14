import java.util.ArrayList;
import java.util.List;

public class Lecturer extends ResearchEmployee {
    private List<Course> courses = new ArrayList<>();

    public Lecturer(String socialSecurityNumber, String name, String email, String researchArea) {
        super(socialSecurityNumber, name, email, researchArea);
    }

    public void addCourse(Course course) {
        for (Course existing : courses) {
            if (existing.getId() == course.getId()) {
                throw new IllegalArgumentException("Курс с таким номером уже существует");
            }
        }
        courses.add(course);
    }
}
