import java.util.*;
// OOP: Inheritance (extends Thread), Polymorphism (override run)

// Thread class responsible for auto-saving student data to a file
class AutoSaveThread extends Thread {

    @Override
    public void run() {
        while (true) {
            try {
                
                java.io.FileWriter fw = new java.io.FileWriter("autosave.txt");

                for (Student s : StudentManagementSystem.students) {
                    fw.write(s.toString() + "\n"); // Use Student.toString() for CSV format
                }

                fw.close();

                Thread.sleep(10000); // 10 seconds

            } catch (Exception e) {
                System.out.println("AutoSave Error: " + e.getMessage());
            }
        }
    }
}
public class StudentManagementSystem {
    public static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Create auto-save background thread
        AutoSaveThread auto = new AutoSaveThread();
        // Set it as a daemon thread (runs in background)
        auto.setDaemon(true);     
        // Start the thread (calls run() automatically) 
        auto.start();             
        int choice;
        do {
            System.out.println("--- Student Management System ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student"); 
            System.out.println("6. Sort Students");   
            System.out.println("7. Exit");            

            System.out.print("Enter choice: "); 

            choice = Integer.parseInt(sc.nextLine());

            switch(choice) {
                case 1: addStudent(); break;
                case 2: viewStudents(); break;
                case 3: searchStudent(); break;
                case 4: deleteStudent(); break;
                case 5: updateStudent(); break; 
                case 6: sortStudents(); break;  
                case 7: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice!");
            }
        } while(choice != 7);
    }

    public static void addStudent() {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(sc.nextLine());
            System.out.print("Enter Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Age: ");
            int age = Integer.parseInt(sc.nextLine());
            System.out.print("Enter GPA: ");
            double gpa = Double.parseDouble(sc.nextLine());

            students.add(new Student(name, age, id, gpa));// Object creation
            System.out.println("Student added successfully!");
        } catch(Exception e) {
            System.out.println("Invalid input! " + e.getMessage());// Exception handling
        }
    }

    public static void viewStudents() {
        if(students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }
         System.out.println("\nTotal Students: " + Student.getStudentCount());//Encapsulation
        for(Student s : students) {
             s.showInfo();// Polymorphism + Abstraction
        }
    }

    public static void searchStudent() {
        System.out.print("Enter ID to search: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean found = false;
        for(Student s : students) {
            if(s.getId() == id) { // Encapsulation
                s.showInfo();// Polymorphism + Abstraction
                found = true;
                break;
            }
        }
        if(!found) System.out.println("Student not found!");
    }

    public static void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        int id = Integer.parseInt(sc.nextLine());
        // removeIf uses lambda to match ID
        boolean removed = students.removeIf(s -> s.getId() == id);// Lambda + Encapsulation
        if(removed) System.out.println("Student deleted successfully!");
        else System.out.println("Student not found!");
    }
    public static void updateStudent() {
        System.out.print("Enter ID to update: ");
        int id = Integer.parseInt(sc.nextLine());
        boolean found = false;

        for(Student s : students) {
            if(s.getId() == id) {
                System.out.print("Enter new Name: ");
                s.setName(sc.nextLine()); // Setter in Student class
                System.out.print("Enter new Age: ");
                s.setAge(Integer.parseInt(sc.nextLine())); // Setter in Student class
                System.out.print("Enter new GPA: ");
                s.setGpa(Double.parseDouble(sc.nextLine())); // Setter in Student class
                System.out.println("Student updated successfully!");
                found = true;
                break;
            }
        }
        if(!found) System.out.println("Student not found!");
    }
    public static void sortStudents() {
    if(students.isEmpty()) {
        System.out.println("No students to sort!");
        return;
    }
     // Sort using Comparator (method reference)
    students.sort(Comparator.comparingInt(Student::getId));
    System.out.println("Students sorted by ID successfully!");
}

}
