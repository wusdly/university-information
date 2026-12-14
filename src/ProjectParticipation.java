public class ProjectParticipation {
    private int hours;
    private ResearchEmployee employee;
    private Project project;

    public ProjectParticipation(ResearchEmployee employee, Project project, int hours) {
        if (hours <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        this.employee = employee;
        this.project = project;
        this.hours = hours;
    }

    public int getHours() {
        return hours;
    }

    public ResearchEmployee getEmployee() {
        return employee;
    }

    public Project getProject() {
        return project;
    }
}
