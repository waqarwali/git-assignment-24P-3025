public class GradeTracker {
    public static void main(String[] args) {
        Student[] students = {
            new Student("Areeba", "S-101", 88, 92, 90),
            new Student("Hamza", "S-102", 81, 86, 84),
            new Student("Maryam", "S-103", 73, 79, 76)
        };

        for (Student student : students) {
            System.out.printf("%s (%s) - Average: %.2f%n",
                    student.getName(), student.getRollNumber(), student.average());
        }
    }
}
