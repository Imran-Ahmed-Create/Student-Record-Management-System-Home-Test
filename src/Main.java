import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagerText textManager = new StudentManagerText("data/students.txt");
        StudentManagerBinary binaryManager = new StudentManagerBinary("data/students.dat");
        StudentManagerSerialized serializedManager = new StudentManagerSerialized("data/students.ser");

        while (true) {
            System.out.println("\n Student Record Management System ");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Generate Report");
            System.out.println("4. Backup Records");
            System.out.println("5. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Enter GPA: ");
                    double gpa = sc.nextDouble();
                    sc.nextLine();
                    Student s = new Student(id, name, dept, gpa);
                    textManager.addStudent(s);
                    break;
                case 2:
                    textManager.displayStudents();
            }
        }
    }
}