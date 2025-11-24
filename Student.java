 // =================== Student Class ===================
// OOP: Class, Object, Inheritance, Encapsulation, Polymorphism, Abstraction
    
    public class Student extends Person implements Displayable {
    private int id;// Encapsulation
    private double gpa;
    private static int studentCount = 0;//static field

    public Student(String name, int age, int id, double gpa) {
        super(name, age);// Inheritance: call Person constructor
        this.id = id;
        this.gpa = gpa;
        studentCount++;
    }

    public int getId() { return id; }// Encapsulation
    public double getGpa() { return gpa; }

    //setter for gpa
    public void setGpa(double gpa) {
        if(gpa >= 0.0 && gpa <= 4.0) this.gpa = gpa;
        else System.out.println("Invalid GPA!");
    }
   // Setter for Name
   public void setName(String name) {
    this.name = name;  // 'name' inherited from Person class
}

  // Setter for Age
   public void setAge(int age) {
    if(age > 0) {
        this.age = age;  // 'age' inherited from Person class
    } else {
        System.out.println("Invalid age!");
    }
}
   //polymorphism
    @Override
    public void showInfo() {
        System.out.println("ID: " + id + ", Name: " + name + ", Age: " + age + ", GPA: " + gpa);
    }

    public static int getStudentCount() { return studentCount; }

    @Override
    public String toString() {
        return id + "," + name + "," + age + "," + gpa;
    }
}


