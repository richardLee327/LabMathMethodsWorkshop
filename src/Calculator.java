public class Calculator {
    private int lastResult;
    private String operation;

    //Constructor
    //donnot need a return type because constructor only initialize an object, not returning?
    public Calculator() {
        this.lastResult = 0;
        this.operation = "None";
    }

    //Non-Static Methods
    public void add(int a, int b) {
        lastResult = a + b;
        operation = "Addition";
    }

    public void display() {
        System.out.println("Last result: " + lastResult);
        System.out.println("Operation: " + operation);
    }

    //Static method: doesn't depend on object state
    public static int multiply(int a, int b) {
        return a * b;
    }
}
