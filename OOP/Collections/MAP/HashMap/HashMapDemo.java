import java.util.HashMap;

class Student {
    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return name + " - " + marks;
    }
}

public class HashMapDemo {
    public static void main(String[] args) {
        HashMap<Integer, Student> map = new HashMap<>();
        map.put(1, new Student("Anindita", 90));
        map.put(2, new Student("Rohit", 85));

        System.out.println(map.get(1));
        map.remove(2);

        for(Integer key : map.keySet()) {
            System.out.println(key + " -> " + map.get(key));
        }
    }
}
