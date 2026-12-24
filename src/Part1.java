
public class Part1 {

    public static void main(String[] args) {

        System.out.println("===== Q1 =====");
        q1();

        System.out.println("\n===== Q2 =====");
        q2();

        System.out.println("\n===== Q3 =====");
        q3();

        System.out.println("\n===== Q4 =====");
        System.out.println(check());

        System.out.println("\n===== Q5 =====");
        q5();

        System.out.println("\n===== Q7 =====");
        q7();
    }

    // Q1: Same word, same object?
    static void q1() {
        String s1 = "java";
        String s2 = "java";
        String s3 = new String("java");

        System.out.println(s1 == s2);
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));
    }

    // Q2: The missing half
    static void q2() {
        int total = 7;
        int count = 2;

        double average = total / count;
        System.out.println(average);

        // Corrected expression
        average = (double) total / count;
        System.out.println(average);
    }

    // Q3: Two labels, one object
    static class Account {
        int balance;
    }

    static void q3() {
        Account x = new Account();
        x.balance = 100;

        Account y = x;
        y.balance = 500;

        System.out.println(x.balance);

        y = new Account();
        y.balance = 1;

        System.out.println(x.balance);
    }

    // Q4: Who speaks last?
    static int check() {
        try {
            System.out.println("A");
            return 1;
        } catch (Exception e) {
            System.out.println("B");
            return 2;
        } finally {
            System.out.println("C");
        }
    }

    // Q5: The exception climbs
    static void level3() {
        System.out.println("L3 start");
        int x = 5 / 0;
        System.out.println("L3 end");
    }

    static void level2() {
        System.out.println("L2 start");
        level3();
        System.out.println("L2 end");
    }

    static void q5() {
        try {
            level2();
        } catch (ArithmeticException e) {
            System.out.println("Caught in main");
        }

        System.out.println("Done");
    }

    // Q7: The label decides
    static class Animal {
        String sound() {
            return "...";
        }
    }

    static class Dog extends Animal {
        @Override
        String sound() {
            return "Woof";
        }

        void fetch() {
            System.out.println("Fetching!");
        }
    }

    static void q7() {
        Animal a = new Dog();

        System.out.println(a.sound());

        // This line does NOT compile:
        // a.fetch();

        // Safe way to call fetch:
        if (a instanceof Dog) {
            Dog dog = (Dog) a;
            dog.fetch();
        }
    }
}
