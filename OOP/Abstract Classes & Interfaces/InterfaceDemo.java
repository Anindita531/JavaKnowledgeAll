interface Animal {
    void sound(); // abstract method
}

interface Pet {
    void play(); // abstract method
}

class Dog implements Animal, Pet {
    @Override
    public void sound() {
        System.out.println("Dog barks");
    }

    @Override
    public void play() {
        System.out.println("Dog plays fetch");
    }
}

class Cat implements Animal, Pet {
    @Override
    public void sound() {
        System.out.println("Cat meows");
    }

    @Override
    public void play() {
        System.out.println("Cat plays with yarn");
    }
}

public class InterfaceDemo {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.play();

        Cat c = new Cat();
        c.sound();
        c.play();
    }
}
