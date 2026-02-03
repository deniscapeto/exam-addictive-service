package com.examaddictive.infrastructure.seed;

import com.examaddictive.domain.model.Exam;
import com.examaddictive.domain.model.Option;
import com.examaddictive.domain.model.Question;
import com.examaddictive.domain.repository.ExamRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
@Profile({"local", "default", "test"})
public class ExamDataSeeder implements CommandLineRunner {

    private final ExamRepository examRepository;

    @Override
    public void run(String... args) {
        if (examRepository.findAll().isEmpty()) {
            log.info("Seeding exam data...");
            examRepository.save(createOopExam());
            log.info("Exam data seeded successfully");
        } else {
            log.info("Exam data already exists, skipping seed");
        }
    }

    private Exam createOopExam() {
        return Exam.builder()
                .id("oop-fundamentals")
                .title("Object-Oriented Programming Fundamentals")
                .description("Test your knowledge of OOP concepts including encapsulation, inheritance, polymorphism, and abstraction.")
                .tags(List.of("programming", "oop", "software development", "computer science"))
                .questions(List.of(
                        Question.builder()
                                .id(1)
                                .question("Which of the following best describes Encapsulation in OOP?")
                                .options(List.of(
                                        Option.builder().id("a").text("The ability of a class to inherit properties from multiple parent classes").build(),
                                        Option.builder().id("b").text("The bundling of data and methods that operate on that data within a single unit, restricting direct access to some components").build(),
                                        Option.builder().id("c").text("The ability of objects to take on many forms").build(),
                                        Option.builder().id("d").text("The process of creating new classes from existing ones").build(),
                                        Option.builder().id("e").text("The ability to define abstract methods in a class").build()
                                ))
                                .correctAnswer("b")
                                .explanation("Encapsulation is one of the four fundamental OOP concepts. It refers to bundling data (attributes) and methods that operate on that data within a single unit (class), while restricting direct access to some of the object's components. This is typically achieved using access modifiers like private, protected, and public. Encapsulation helps protect the internal state of an object and provides a controlled interface for interacting with it.")
                                .build(),
                        Question.builder()
                                .id(2)
                                .question("Consider the following statements about Inheritance:\n\nA. It allows a class to inherit properties and methods from another class\nB. It promotes code reusability\nC. A subclass can only have one direct parent class in single inheritance\nD. The subclass can override methods from the parent class\n\nWhich statements are correct?")
                                .options(List.of(
                                        Option.builder().id("a").text("Only A and B are correct").build(),
                                        Option.builder().id("b").text("Only A, B, and C are correct").build(),
                                        Option.builder().id("c").text("Only B, C, and D are correct").build(),
                                        Option.builder().id("d").text("All statements (A, B, C, and D) are correct").build(),
                                        Option.builder().id("e").text("Only A and D are correct").build()
                                ))
                                .correctAnswer("d")
                                .explanation("All statements are correct about inheritance:\n\nA. Inheritance allows a child class to inherit attributes and methods from a parent class.\nB. This promotes code reusability since common functionality can be defined once in the parent class.\nC. In single inheritance (used by languages like Java), a class can only extend one parent class directly.\nD. Method overriding allows subclasses to provide specific implementations of methods defined in the parent class.")
                                .build(),
                        Question.builder()
                                .id(3)
                                .question("What is Polymorphism in OOP?")
                                .options(List.of(
                                        Option.builder().id("a").text("The ability to hide implementation details from the user").build(),
                                        Option.builder().id("b").text("The ability to create multiple instances of a class").build(),
                                        Option.builder().id("c").text("The ability of different objects to respond to the same method call in different ways").build(),
                                        Option.builder().id("d").text("The ability to define private variables in a class").build(),
                                        Option.builder().id("e").text("The ability to create static methods in a class").build()
                                ))
                                .correctAnswer("c")
                                .explanation("Polymorphism (meaning \"many forms\") allows objects of different classes to be treated as objects of a common parent class. The same method call can behave differently depending on which object receives it. There are two types: compile-time (method overloading) and runtime (method overriding). For example, a draw() method might work differently for Circle, Rectangle, and Triangle objects, but you can call draw() on any Shape without knowing its specific type.")
                                .build(),
                        Question.builder()
                                .id(4)
                                .question("What is an Abstract Class?")
                                .options(List.of(
                                        Option.builder().id("a").text("A class that cannot have any methods").build(),
                                        Option.builder().id("b").text("A class that can be instantiated directly").build(),
                                        Option.builder().id("c").text("A class that cannot be instantiated and may contain abstract methods that must be implemented by subclasses").build(),
                                        Option.builder().id("d").text("A class that only contains static methods").build(),
                                        Option.builder().id("e").text("A class that cannot be inherited").build()
                                ))
                                .correctAnswer("c")
                                .explanation("An abstract class is a class that cannot be instantiated directly - you cannot create objects from it using \"new\". It serves as a blueprint for other classes and may contain abstract methods (methods without implementation) that must be implemented by concrete subclasses. Abstract classes can also have regular methods with implementations. They are useful when you want to define a common interface and some shared functionality for related classes.")
                                .build(),
                        Question.builder()
                                .id(5)
                                .question("Consider the following statements about Interfaces:\n\nA. An interface defines a contract that implementing classes must follow\nB. In Java, a class can implement multiple interfaces\nC. Interfaces can contain concrete method implementations (since Java 8)\nD. Interface methods are implicitly public\n\nWhich statements are correct?")
                                .options(List.of(
                                        Option.builder().id("a").text("Only A and B are correct").build(),
                                        Option.builder().id("b").text("Only A, B, and D are correct").build(),
                                        Option.builder().id("c").text("Only A and C are correct").build(),
                                        Option.builder().id("d").text("All statements (A, B, C, and D) are correct").build(),
                                        Option.builder().id("e").text("Only B and D are correct").build()
                                ))
                                .correctAnswer("d")
                                .explanation("All statements are correct about interfaces:\n\nA. Interfaces define a contract - a set of methods that implementing classes must provide.\nB. Unlike inheritance, a class can implement multiple interfaces, allowing a form of multiple inheritance.\nC. Since Java 8, interfaces can have default methods with implementations, and static methods.\nD. All interface methods are implicitly public (and abstract, unless they are default or static methods).")
                                .build(),
                        Question.builder()
                                .id(6)
                                .question("What is the difference between method Overloading and method Overriding?")
                                .options(List.of(
                                        Option.builder().id("a").text("Overloading occurs at runtime, while Overriding occurs at compile time").build(),
                                        Option.builder().id("b").text("Overloading uses the same method signature, while Overriding uses different signatures").build(),
                                        Option.builder().id("c").text("Overloading is having multiple methods with the same name but different parameters in the same class, while Overriding is redefining a parent class method in a subclass").build(),
                                        Option.builder().id("d").text("They are the same concept with different names").build(),
                                        Option.builder().id("e").text("Overloading can only be done with constructors, while Overriding works with any method").build()
                                ))
                                .correctAnswer("c")
                                .explanation("Method Overloading (compile-time polymorphism) occurs when multiple methods in the same class have the same name but different parameter lists (different number, types, or order of parameters). The compiler determines which method to call based on the arguments.\n\nMethod Overriding (runtime polymorphism) occurs when a subclass provides a specific implementation for a method already defined in its parent class. The method must have the same name, return type, and parameters. The JVM determines which method to call at runtime based on the actual object type.")
                                .build(),
                        Question.builder()
                                .id(7)
                                .question("What is the purpose of the \"super\" keyword in OOP?")
                                .options(List.of(
                                        Option.builder().id("a").text("To create a new instance of the parent class").build(),
                                        Option.builder().id("b").text("To access methods and constructors of the parent class from a subclass").build(),
                                        Option.builder().id("c").text("To make a method final and prevent overriding").build(),
                                        Option.builder().id("d").text("To define a superclass").build(),
                                        Option.builder().id("e").text("To create static methods").build()
                                ))
                                .correctAnswer("b")
                                .explanation("The \"super\" keyword is used in a subclass to refer to its immediate parent class. It has three main uses:\n\n1. To call the parent class constructor: super() or super(arguments)\n2. To call a parent class method that has been overridden: super.methodName()\n3. To access parent class fields: super.fieldName\n\nThis is particularly useful when you want to extend the behavior of a parent method rather than completely replace it, or when you need to call the parent constructor to properly initialize inherited fields.")
                                .build(),
                        Question.builder()
                                .id(8)
                                .question("Consider the following statements about Composition vs Inheritance:\n\nA. Composition represents a \"has-a\" relationship\nB. Inheritance represents an \"is-a\" relationship\nC. Composition is generally more flexible than inheritance\nD. \"Favor composition over inheritance\" is a common design principle\n\nWhich statements are correct?")
                                .options(List.of(
                                        Option.builder().id("a").text("Only A and B are correct").build(),
                                        Option.builder().id("b").text("Only A, B, and C are correct").build(),
                                        Option.builder().id("c").text("Only C and D are correct").build(),
                                        Option.builder().id("d").text("All statements (A, B, C, and D) are correct").build(),
                                        Option.builder().id("e").text("Only A and D are correct").build()
                                ))
                                .correctAnswer("d")
                                .explanation("All statements are correct:\n\nA. Composition represents \"has-a\" - e.g., a Car has an Engine.\nB. Inheritance represents \"is-a\" - e.g., a Dog is an Animal.\nC. Composition is more flexible because it allows changing behavior at runtime by swapping components, while inheritance is fixed at compile time.\nD. \"Favor composition over inheritance\" is a key principle from the Gang of Four Design Patterns book. Composition leads to more flexible, maintainable code because it reduces tight coupling between classes.")
                                .build(),
                        Question.builder()
                                .id(9)
                                .question("What is the Liskov Substitution Principle (LSP)?")
                                .options(List.of(
                                        Option.builder().id("a").text("A class should have only one reason to change").build(),
                                        Option.builder().id("b").text("Objects of a superclass should be replaceable with objects of its subclasses without affecting program correctness").build(),
                                        Option.builder().id("c").text("High-level modules should not depend on low-level modules").build(),
                                        Option.builder().id("d").text("A class should be open for extension but closed for modification").build(),
                                        Option.builder().id("e").text("Clients should not be forced to depend on interfaces they do not use").build()
                                ))
                                .correctAnswer("b")
                                .explanation("The Liskov Substitution Principle (LSP), part of the SOLID principles, states that objects of a superclass should be replaceable with objects of any of its subclasses without breaking the application. This means subclasses must honor the contracts established by their parent classes.\n\nA classic violation example: if Bird has a fly() method, and Penguin extends Bird, the program breaks because penguins can't fly. The solution is to restructure the hierarchy so that the \"is-a\" relationship truly holds.\n\nThe other options describe: (A) Single Responsibility, (C) Dependency Inversion, (D) Open-Closed, and (E) Interface Segregation principles.")
                                .build(),
                        Question.builder()
                                .id(10)
                                .question("What is a Constructor in OOP?")
                                .options(List.of(
                                        Option.builder().id("a").text("A method that destroys objects when they are no longer needed").build(),
                                        Option.builder().id("b").text("A special method that is automatically called when an object is created, used to initialize the object's state").build(),
                                        Option.builder().id("c").text("A static method that can only be called on the class itself").build(),
                                        Option.builder().id("d").text("A method that converts one object type to another").build(),
                                        Option.builder().id("e").text("A method that must return a value").build()
                                ))
                                .correctAnswer("b")
                                .explanation("A constructor is a special method that is automatically invoked when a new object is created using the \"new\" keyword. Its primary purpose is to initialize the object's state by setting initial values for its fields.\n\nKey characteristics of constructors:\n- They have the same name as the class\n- They have no return type (not even void)\n- They can be overloaded (multiple constructors with different parameters)\n- If no constructor is defined, the compiler provides a default no-argument constructor\n- They can call other constructors using this() or the parent constructor using super()")
                                .build()
                ))
                .build();
    }
}
