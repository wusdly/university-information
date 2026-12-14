import java.util.ArrayList;
import java.util.List;

public class ResearchEmployee extends Employee {
    private String researchArea;
    private List<Institute> institutes = new ArrayList<>();
    private List<ProjectParticipation> participations = new ArrayList<>();

    public ResearchEmployee(String socialSecurityNumber, String name, String email,
                            String researchArea) {
        super(socialSecurityNumber, name, email);
        this.researchArea = researchArea;
    }

    public void addInstitute(Institute institute) {
        if (!institutes.contains(institute)) {
            institutes.add(institute);
        }
    }

    public ProjectParticipation joinProject(Project project, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        for (ProjectParticipation participation : participations) {
            if (participation.getProject() == project) {
                throw new IllegalArgumentException("Сотрудник уже участвует в проекте");
            }
        }
        ProjectParticipation participation = new ProjectParticipation(this, project, hours);
        participations.add(participation);
        return participation;
    }

    public String getResearchArea() {
        return researchArea;
    }
}
