import java.util.ArrayList;
import java.util.List;

public class Faculty {
    private String name;
    private List<Institute> institutes = new ArrayList<>();
    private Employee dean;

    public Faculty(String name) {
        this.name = name;
    }

    public void addInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    public void setDean(Employee dean) {
        this.dean = dean;
    }

    public String getName() {
        return name;
    }

    public Employee getDean() {
        return dean;
    }
}
