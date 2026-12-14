import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        University university = new University();

        System.out.println("Университетская информационная система");
        System.out.println("Нажмите Enter, чтобы использовать значение в скобках.");

        Faculty faculty = new Faculty(readText(scanner, "Факультет", "ФКН"));
        university.addFaculty(faculty);

        Institute institute = new Institute(
                readText(scanner, "Кафедра", "Программная инженерия"),
                readText(scanner, "Адрес", "Университетская площадь, 1"));
        faculty.addInstitute(institute);

        AdministrativeEmployee dean = new AdministrativeEmployee(
                "001", readText(scanner, "Имя декана", "Иванов Иван"),
                "dean@example.com");
        university.addEmployee(dean);
        faculty.setDean(dean);

        Lecturer lecturer = new Lecturer(
                "002", readText(scanner, "Имя преподавателя", "Петров Петр"),
                readText(scanner, "Email преподавателя", "petrov@example.com"),
                readText(scanner, "Область исследований", "Программные системы"));
        university.addEmployee(lecturer);
        lecturer.addInstitute(institute);

        String projectName = readText(scanner, "Название проекта", "Информационная система");
        LocalDate startDate = readDate(scanner, "Дата начала", LocalDate.of(2026, 12, 1));
        LocalDate endDate;
        do {
            endDate = readDate(scanner, "Дата окончания", LocalDate.of(2027, 5, 31));
            if (endDate.isBefore(startDate)) {
                System.out.println("Дата окончания не может быть раньше даты начала.");
            }
        } while (endDate.isBefore(startDate));

        Project project = new Project(projectName, startDate, endDate);
        int hours = readPositiveInt(scanner, "Часы участия в проекте", 40);
        ProjectParticipation participation = lecturer.joinProject(project, hours);

        Course course = new Course(1,
                readText(scanner, "Название курса", "Объектно-ориентированное программирование"),
                readPositiveInt(scanner, "Часы курса в неделю", 4));
        lecturer.addCourse(course);

        System.out.println();
        System.out.println("===== Информация об университете =====");
        System.out.println("Факультет: " + faculty.getName());
        System.out.println("Кафедра: " + institute.getName());
        System.out.println("Адрес: " + institute.getAddress());
        System.out.println("Декан: " + faculty.getDean().getName());
        System.out.println("Количество сотрудников: " + university.getNumberOfEmployees());
        System.out.println("Преподаватель: " + lecturer.getName());
        System.out.println("Социальный код: " + lecturer.getSocialSecurityNumber());
        System.out.println("Email: " + lecturer.getEmail());
        System.out.println("Область исследований: " + lecturer.getResearchArea());
        System.out.println("Проект: " + participation.getProject().getName());
        System.out.println("Период: " + project.getStartDate() + " — " + project.getEndDate());
        System.out.println("Часы участия: " + participation.getHours());
        System.out.println("Курс №" + course.getId() + ": " + course.getName());
        System.out.println("Часов в неделю: " + course.getWeeklyDuration());
        scanner.close();
    }

    private static String readText(Scanner scanner, String label, String defaultValue) {
        System.out.print(label + " [" + defaultValue + "]: ");
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? defaultValue : value;
    }

    private static int readPositiveInt(Scanner scanner, String label, int defaultValue) {
        while (true) {
            try {
                int value = Integer.parseInt(readText(scanner, label, String.valueOf(defaultValue)));
                if (value > 0) {
                    return value;
                }
            } catch (NumberFormatException e) {
            }
            System.out.println("Введите целое положительное число.");
        }
    }

    private static LocalDate readDate(Scanner scanner, String label, LocalDate defaultValue) {
        while (true) {
            try {
                return LocalDate.parse(readText(scanner, label + " (ГГГГ-ММ-ДД)", defaultValue.toString()));
            } catch (DateTimeParseException e) {
                System.out.println("Введите дату в формате ГГГГ-ММ-ДД.");
            }
        }
    }
}
