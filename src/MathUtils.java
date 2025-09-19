//five static methods
public class MathUtils {
    public static void main(String[] args) {
        System.out.println(average(1,3));
        System.out.println(slope(0,0,2,4));
        System.out.println(distance(0,0,1,1));
        System.out.println(add(1,3));
        System.out.println(add(3.4,9.2));

    }

    //Average
    public static double average(int x, int y) {
        return (x+y) / 2.0;
    }

    //Slope
    public static double slope(int x1, int y1, int x2, int y2) {
        return (double) (y2-y1) / (x2-x1);
    }

    //Difference
    public static int difference(int x, int y){
        return (x-y);
    }

    //Square
    public static int square(int x){
        return (x*x);
    }

    //Distance
    public static double distance(int x1, int y1, int x2, int y2) {
        return Math.sqrt(square(difference(x2, x1)) + square(difference(y2, y1)));
    }

    // "Method Overloading"

    //Add two integers
    public static int add(int x, int y) {
        return x + y;
    }
    //Add two doubles
    public static double add (double x, double y) {
        return x + y;
    }
    // two methods in the same class can have the same name but different parameter lists (int, double...)
    // Java compilers chooses which one to run based on teh types and number of arguments.
}

/* Reflection
1. Methods are useful in programming because it allows you to reuse code over and over again without
having to copy and paste the same code. It is also better for improvement and maintenance because you simply
need to change the things inside the method. It also enhances the organization of the code.
2. A static method belongs to the class itself and doesn't need to use the object's data, while a
non-static method has to be called from an individual object. For example, the static method distance() in
MathUtils class can be called anywhere in the class without creating any extra objects. While in the Calculator
class, the method add() and display() has to be called on a specific object (calc1, calc2), and will only
do the operation using the data from this specific object.
3. You should use "void" as a return type when you want to just perform an action (i.e. printing) or modify the
values of the variables. When you want to return something, you shouldn't use void.
4. Method overloading works when multiple methods have the same name but different parameter types (i.e. int,
doubles, booleans). It is useful because Java automatically choose on the correct version based on type of
values you input.
5. It is important to use my own methods in hte "distance" function because otherwise you will have to type in
the whole complicated equation. Plus, it would be useful if we don't use the methods we created.
 */