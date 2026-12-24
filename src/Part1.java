
public class Part1 {

    public static void main(String[] args) {

        System.out.println("===== Q1: STRING POOL =====");
        q1();

        System.out.println("\n===== Q2: INTEGER DIVISION =====");
        q2();

        System.out.println("\n===== Q3: REFERENCE VARIABLES =====");
        q3();

        System.out.println("\n===== Q4: TRY CATCH FINALLY =====");
        q4();

        System.out.println("\n===== Q5: EXCEPTION PROPAGATION =====");
        q5();

        System.out.println("\n===== Q6: EXCEPTION TYPES =====");
        q6();

        System.out.println("\n===== Q7: POLYMORPHISM =====");
        q7();
    }

    // Q1
    static void q1() {
        String a = "Java";
        String b = "Java";
        String c = new String("Java");

        System.out.println(a == b);
        System.out.println(a == c);
        System.out.println(a.equals(c));
    }

    // Q2
    static void q2() {
        int result = 5 / 2;
        double result2 = (double) 5 / 2;

        System.out.println(result);
        System.out.println(result2);
    }

    // Q3
    static class Box {
        int value;
    }

    static void q3() {
        Box first = new Box();
        first.value = 500;

        Box second = first;

        System.out.println(first.value);
        System.out.println(second.value);

        second.value = 700;

        System.out.println(first.value);
    }

    // Q4
    static void q4() {
        try {
            System.out.println("A");
            int result = 10 / 0;
            System.out.println("B");
        } catch (ArithmeticException e) {
            System.out.println("C");
        } finally {
            System.out.println("1");
        }
    }

    // Q5
    static void method3() {
        throw new ArithmeticException("Exception in method3");
    }

    static void method2() {
        method3();
    }

    static void method1() {
        method2();
    }

    static void q5() {
        try {
            method1();
            System.out.println("After method1");
        } catch (ArithmeticException e) {
            System.out.println("Exception caught in main");
        }
    }

    // Q6
    static void q6() {

        // Unchecked exception
        try {
            int result = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("Unchecked exception caught");
        }

        // Checked exception
        try {
            Thread.sleep(100);
            System.out.println("Checked exception example completed");
        } catch (InterruptedException e) {
            System.out.println("Interrupted exception caught");
            Thread.currentThread().interrupt();
        }
    }

    // Q7
    static class Animal {
        void sound() {
            System.out.println("Animal sound");
        }
    }

    static class Dog extends Animal {
        @Override
        void sound() {
            System.out.println("Woof");
        }

        void fetch() {
            System.out.println("Dog is fetching");
        }
    }

    static void q7() {
        Animal animal = new Dog();

        animal.sound();

        // animal.fetch();
        // Compilation error: fetch() is not available
        // through the Animal reference.

        Dog dog = (Dog) animal;
        dog.fetch();
    }
}

