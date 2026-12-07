public class Student {
    private final String name;
    private final String rollNumber;
    private final int[] marks;

    public Student(String name, String rollNumber, int... marks) {
        if (marks.length == 0) {
            throw new IllegalArgumentException("At least one mark is required.");
        }
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks.clone();
    }

    public String getName() {
        return name;
    }

    public String getRollNumber() {
        return rollNumber;
    }

    public double average() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.length;
    }

    public String grade() {
        double score = average();
        if (score >= 90) return "A";
        if (score >= 70) return "B";
        if (score >= 60) return "C";
        if (score >= 50) return "D";
        return "F";
    }
}
