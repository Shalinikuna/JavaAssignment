// AssignmentSolution.java
// Demonstrates Method Overloading and Method Overriding

// ======================
// 1. METHOD OVERLOADING
// ======================
class DataProcessor {

    // Overloaded method with int parameter
    public void processData(int number) {
        System.out.println("Processing integer data: " + number);
    }

    // Overloaded method with String parameter (CHAINED)
    public void processData(String text) {
        System.out.println("Processing string data: \"" + text + "\"");

        // Chaining: calling int version internally
        int length = text.length();
        processData(length);
    }
}

// ======================
// 2. METHOD OVERRIDING
// ======================
class Animal {

    public void makeSound() {
        System.out.println("The animal makes a generic sound.");
    }
}

class Dog extends Animal {

    @Override
    public void makeSound() {
        System.out.println("The dog barks.");
    }
}

// ======================
// 3. MAIN CLASS
// ======================
public class AssignmentSolution {

    public static void main(String[] args) {

        // ---- Method Overloading Demo ----
        DataProcessor processor = new DataProcessor();

        processor.processData(10);          // Integer version
        processor.processData("Hello");     // String version (chained call)

        // ---- Method Overriding Demo ----
        Animal animal = new Animal();
        Animal dog = new Dog();   // Polymorphism

        animal.makeSound();   // Parent class method
        dog.makeSound();      // Overridden child class method
    }
}

/*
========================
EXPECTED OUTPUT:
========================

Processing integer data: 10
Processing string data: "Hello"
Processing integer data: 5
The animal makes a generic sound.
The dog barks.

*/
