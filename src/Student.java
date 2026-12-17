public class Student {
    private int id;
    private String name;
    private double grade; // 0 to 100

    public Student(int id, String name, double grade) {
        this.id = id;
        this.name = name;
        this.grade = grade;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    public String getLetterGrade() {
        if (grade >= 90) return "A";
        if (grade >= 85) return "A-";
        if (grade >= 80) return "B+";
        if (grade >= 75) return "B";
        if (grade >= 70) return "C+";
        if (grade >= 65) return "C";
        if (grade >= 60) return "D";
        return "F";
    }
}
