import java.io.*;
import java.util.*;

public class StudentManagerSerialized {
    private File file;

    public StudentManagerSerialized(String filename) {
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
        List<Student> students = getAllStudents();
        students.add(student);
        saveAllStudents(students);
    }

    @SuppressWarnings("unchecked")
    public List<Student> getAllStudents() {
        if (file.length() == 0) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error reading students: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    private void saveAllStudents(List<Student> students) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }
    public void displayStudents() {
        for (Student s : getAllStudents()) {
            System.out.println(s);
        }
    }
    public Student searchStudentByID(String id) {
        for (Student s : getAllStudents()) {
            if (s.getStudentID().equals(id)) return s;
        }
        return null;
    }

    public void updateStudent(String id, Student updatedStudent) {
        List<Student> students = getAllStudents();
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getStudentID().equals(id)) {
                students.set(i, updatedStudent);
                break;
            }
        }
        saveAllStudents(students);
    }
    public void deleteStudent(String id) {
        List<Student> students = getAllStudents();
        students.removeIf(s -> s.getStudentID().equals(id));
        saveAllStudents(students);
    }
}
