import java.io.*;
import java.util.*;

public class StudentManagerBinary {
    private File file;

    public StudentManagerBinary(String filename) {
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
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file, true))) {
            dos.writeUTF(student.getStudentID());
            dos.writeUTF(student.getName());
            dos.writeUTF(student.getDepartment());
            dos.writeDouble(student.getGpa());
        } catch (IOException e) {
            System.out.println("Error writing student: " + e.getMessage());
        }
    }

    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        try (DataInputStream dis = new DataInputStream(new FileInputStream(file))) {
            while (dis.available() > 0) {
                String id = dis.readUTF();
                String name = dis.readUTF();
                String dept = dis.readUTF();
                double gpa = dis.readDouble();
                students.add(new Student(id, name, dept, gpa));
            }
        } catch (IOException e) {
            System.out.println("Error reading students: " + e.getMessage());
        }
        return students;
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
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            for (Student s : students) {
                if (s.getStudentID().equals(id)) {
                    s = updatedStudent; // replace
                }
                dos.writeUTF(s.getStudentID());
                dos.writeUTF(s.getName());
                dos.writeUTF(s.getDepartment());
                dos.writeDouble(s.getGpa());
            }
        } catch (IOException e) {
            System.out.println("Error updating student: " + e.getMessage());
        }
    }
    public void deleteStudent(String id) {
        List<Student> students = getAllStudents();
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(file))) {
            for (Student s : students) {
                if (!s.getStudentID().equals(id)) {
                    dos.writeUTF(s.getStudentID());
                    dos.writeUTF(s.getName());
                    dos.writeUTF(s.getDepartment());
                    dos.writeDouble(s.getGpa());
                }
            }
        } catch (IOException e) {
            System.out.println("Error deleting student: " + e.getMessage());
        }
    }
}
