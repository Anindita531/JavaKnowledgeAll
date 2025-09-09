import java.util.ArrayList;

class Student {
    String name;
    int roll;

    Student(String name, int roll) {
        this.name = name;
        this.roll = roll;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll: " + roll);
    }
}

public class CollectionDemo {
    public static void main(String[] args) {
        ArrayList<Student> students = new ArrayList<>();
        students.addLast(new Student("John", 1));
        students.add(new Student("Anindita", 1));
        students.add(new Student("Rohit", 2));
        students.add(new Student("Priya", 3));
        students.add(new Student("Suresh", 4)); 
        students.add(new Student("Meera", 5));
       //add in the middle
        students.add(2, new Student("Rahul", 6));
        //add at the end
       
        students.add(new Student("Kavita", 21));
        students.add(new Student("Ramesh", 22));
     
        students.add(new Student("Lakshmi", 24));   
        students.add(new Student("Vinay", 25));
        for (Student s : students) {
            s.display();
        }
    }
}
