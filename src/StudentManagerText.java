import java.io.*;
import java.util.*;

public class StudentManagerText {
    private File file;

    public StudentManagerText(String filename) {
        file = new File(filename);
        try {
            if (!file.exists()) {
                file.getParentFile().mkdirs();
                file.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error creating file: " + e.getMessage());
        }
    }

    public void addStudent(Student student) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file, true))) {
            pw.println(student.getStudentID() + "," +
                    student.getName() + "," +
                    student.getDepartment() + "," +
                    student.getGpa());
        } catch (IOException e) {
            System.out.println("Error writing student: " + e.getMessage());
        }
    }

    public void displayStudents() {
        try (Scanner sc = new Scanner(file)) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                if (parts.length == 4) {
                    Student s = new Student(parts[0], parts[1], parts[2], Double.parseDouble(parts[3]));
                    System.out.println(s);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}
