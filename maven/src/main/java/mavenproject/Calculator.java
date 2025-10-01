package mavenproject;

/**
 * A simple Calculator with basic arithmetic operations.
 */


public class Calculator {
    
    public int add(int a, int b) {
        return a + b;
    }

    public int sub(int a, int b) {
        return a - b;
    }

    public int mul(int a, int b) {
        return a * b;
    }

    public int div(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Division by zero not allowed");
        }
        return a / b;
    }

    // A main method to quickly try the calculator
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("2 + 3 = " + c.add(2, 3));
        System.out.println("10 - 4 = " + c.sub(10, 4));
        System.out.println("6 * 7 = " + c.mul(6, 7));
        System.out.println("20 / 5 = " + c.div(20, 5));
    }
}