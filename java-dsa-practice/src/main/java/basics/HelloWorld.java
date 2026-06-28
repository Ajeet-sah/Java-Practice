package basics;

import java.util.Scanner;

/**
 * A small starter class for Java basics practice.
 */
public class HelloWorld {
    public void solve() {
        System.out.println("AJeet sah, Java!");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int age = 10;
        double salary = 10000;
        char grade = 'A';
        boolean isJavaFun = true;
        String name = "AJeet sah";
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Salary: " + salary);
        System.out.println("Grade: " + grade);
        System.out.println("Is Java Fun: " + isJavaFun);

        // user input
        System.out.println("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.println("Enter second number: ");
        int num2 = sc.nextInt();

        // method call
        int sum = add(num1, num2);

        // if else
        if (sum % 2 == 0) {
            System.out.println("The sum is even.");
        } else {
            System.out.println("The sum is odd.");
        }

        // for loop
        System.out.println("\nfor loop example:");
        for (int i = 0; i < 5; i++) {
            System.out.println("Iteration: " + i);
        }

        System.out.println("Sum: " + sum);
        new HelloWorld().solve();
    }

    private static int add(int a, int b) {
        return a + b;
    }
}
