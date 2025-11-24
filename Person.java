// =================== Person Class ===================
// OOP: Class, Encapsulation, Inheritance 
   
   public class Person {
    protected String name;//subclass access possible
    protected int age;
     //constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    //method
    public void showInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
 

