class Student {
    String name;
    int roll;
    double marks;

    void showDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + marks);
        System.out.println("----------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Anindita";
        s1.roll = 101;
        s1.marks = 92.5;

        Student s2 = new Student();
        s2.name = "Ravi";
        s2.roll = 102;
        s2.marks = 85.0;

        Student s3 = new Student();
        s3.name = "Priya";
        s3.roll = 103;
        s3.marks = 78.5;

        s1.showDetails();
        s2.showDetails();
        s3.showDetails();
    }
}
