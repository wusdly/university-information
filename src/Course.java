public class Course {
    private int id;
    private String name;
    private int weeklyDuration;

    public Course(int id, String name, int weeklyDuration) {
        if (weeklyDuration <= 0) {
            throw new IllegalArgumentException("Количество часов должно быть положительным");
        }
        this.id = id;
        this.name = name;
        this.weeklyDuration = weeklyDuration;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getWeeklyDuration() {
        return weeklyDuration;
    }
}
