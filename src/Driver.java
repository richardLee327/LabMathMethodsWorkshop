public class Driver {
    public static void main(String[] args) {
        Calculator calc1 = new Calculator();
        calc1.add(5,3);
        calc1.display();

        Calculator calc2 = new Calculator();
        calc2.add(10,7);
        calc2.display();

        System.out.println(Calculator.multiply(4,6));


        //you can call multiply() without creating an object (static)
        //ou cannot call add() without an object (non-static)

    }
}