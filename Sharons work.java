// Parent class
class Dog {
    public void bark() {
        System.out.println("Dog makes a sound - barking");
    }
}

// Child class
class Puppy extends Dog {
    @Override
    public void bark() {
        System.out.println("Puppy barks");
    }
}

// Main class to demonstrate dynamic binding
public class MainApp {
    public static void main(String[] args) {
        Dog myDog = new Puppy(); // Parent reference, child object
        myDog.bark();            // Dynamic binding occurs here
    }
}
