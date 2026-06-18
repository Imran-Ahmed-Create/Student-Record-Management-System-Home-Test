-	Student Record Management System (Home Test)
  -	Imran Ahmed

This project is my Student Record Management System.  I slowly figured it out by using different sources
                        -  I started by creating a simple `Student` class with fields like ID, name, department, and GPA. Then I built managers that handle storing and retrieving students in three different ways:
- Text files: I used 'Scanner' and `PrintWriter`. This was the easiest to understand because I could open the file and see the data directly.
- Binary files: I used `DataInputStream` and `DataOutputStream`. This was harder because the data isn’t human‑readable, but I learned that it’s more efficient.
- Object serialization: I marked my `Student` class as `Serializable` and used ObjectOutputStream and ObjectInputStream. This was actually the simplest because I could save and load whole objects.
I started with text files because they’re easy to understand. Then I tried binary files to see how data can be stored more compactly.

•	Serialization was not taught in class, but I decided to explore it on my own. I learned that serialization lets me save and load entire objects without manually handling each field. I don’t see it as the only option — text and binary files are equally valid — but serialization was something extra I tried because I wanted to understand how Java can store whole objects. I used Copilot and online tutorials to guide me, and I found it surprisingly simple once I practiced.

•	After that, I added more features:
- Reports: I wrote a class that calculates total students, highest GPA, lowest GPA, and average GPA.
- Backup utility: I used buffered streams to copy files safely.
- Exception handling: I wrapped everything in try‑catch blocks so the program doesn’t crash.

•	Sources I Used
- My class slides and notes
- A online reference book
- Microsoft Copilot for guidance and explanations
- Some online tutorialsI checked when I got stuck
  
•	How It Works
The program has a menu interface (Main.java) where I can:
- Add a student
- Display students
- Search, update, and delete records
- Generate reports
- Create backups
•	I used a `data/` folder to keep all the files organized. The program will create the files automatically when running  it.

  =My project demonstrates:

Classes & Objects
Encapsulation
Inheritance
Polymorphism
File handling (Text, Binary, Serialization)
Streams (Data, Object, Buffered)
Exception handling
Utility classes and reports

- Classes & Objects
Student.java is your model class with attributes (ID, name, department, GPA).

You create objects like Student s = new Student(id, name, dept, gpa); in Main.java.

- Encapsulation
Fields in Student are private.

You access them through getters and setters (e.g., getName(), setGpa()), which is the essence of encapsulation.

- Inheritance
You’ve got Person → Student (in the earlier School Management example).

Even if your current project doesn’t emphasize inheritance heavily, you can easily mention that you understand it and practiced it in smaller demos.

- Polymorphism
Overriding: In your managers, methods like updateStudent() or deleteStudent() override behavior depending on the storage type (Text, Binary, Serialized).

Overloading: You can show how constructors or methods can be overloaded (e.g., multiple ways to create a Student).

- Files & Streams
Text files: PrintWriter and Scanner in StudentManagerText.

Binary files: DataOutputStream and DataInputStream in StudentManagerBinary.
Serialization: ObjectOutputStream and ObjectInputStream in StudentManagerSerialized.

Buffered streams: in BackupUtility.

- Exception Handling
Every file operation is wrapped in try-catch.
Example: catching IOException or FileNotFoundException so the program doesn’t crash.

- Reports & Utility
ReportGenerator shows you can process collections of objects and calculate statistics.
This demonstrates working with loops, conditions, and data structures.

•	I didn’t understand everything at once and still may not to the core. I used my slides to get the basics, I asked Copilot when I was confused, and I practiced until I could explain it myself. I can say I understand how to store and manage data in Java.
