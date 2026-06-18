import java.util.List;

public class ReportGenerator {
    public static void generateReport(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No students available for report.");
            return;
        }

        int total = students.size();
        double highest = students.stream().mapToDouble(Student::getGpa).max().orElse(0);
        double lowest = students.stream().mapToDouble(Student::getGpa).min().orElse(0);
        double average = students.stream().mapToDouble(Student::getGpa).average().orElse(0);

        System.out.println("Student Report");
        System.out.println("Total Students: " + total);
        System.out.println("Highest GPA: " + highest);
        System.out.println("Lowest GPA: " + lowest);
        System.out.println("Average GPA: " + average);
    }
}
