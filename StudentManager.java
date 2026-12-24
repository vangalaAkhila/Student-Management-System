
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class StudentManager {

    private ArrayList<Student> students = new ArrayList<>();

    // Add Student
    public void addStudent(Student s) {

        if (searchById(s.getId()) != null) {
            System.out.println("Student ID already exists!");
            return;
        }

        students.add(s);
        saveToFile();

        System.out.println("Student added successfully!");
    }

    // View Students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            s.display();
            System.out.println("--------------------");
        }
    }

    // Search by ID
    private Student searchById(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Search Student
    public void searchStudent(int id) {

        Student s = searchById(id);

        if (s != null) {
            s.display();
        } else {
            System.out.println("Student not found.");
        }
    }

    // Update Student
    public void updateStudent(int id, String name, int age, String course) {

        Student s = searchById(id);

        if (s != null) {
            s.setName(name);
            s.setAge(age);
            s.setCourse(course);

            saveToFile();

            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Delete Student
    public void deleteStudent(int id) {

        Student s = searchById(id);

        if (s != null) {
            students.remove(s);
            saveToFile();

            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found.");
        }
    }

    // Save data into file
    public void saveToFile() {

        try (FileWriter writer = new FileWriter("students.txt")) {

            for (Student s : students) {
                writer.write(
                    s.getId() + "," +
                    s.getName() + "," +
                    s.getAge() + "," +
                    s.getCourse() + "\n"
                );
            }

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load data from file
    public void loadFromFile() {

        try (BufferedReader reader =
                 new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",", -1);

                if (data.length != 4) {
                    continue;
                }

                try {
                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    int age = Integer.parseInt(data[2]);
                    String course = data[3];

                    if (searchById(id) == null) {
                        students.add(new Student(id, name, age, course));
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Skipping invalid student record.");
                }
            }

            System.out.println("Student records loaded successfully!");

        } catch (IOException e) {
            System.out.println("No previous student records found.");
        }
    }
}
