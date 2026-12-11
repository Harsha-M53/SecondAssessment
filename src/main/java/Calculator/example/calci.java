package Calculator.example;

public class calci {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public boolean isPositive(int number) {
        return number > 0;
    }

    public static void main(String[] args) {
        calci calc = new calci();

        System.out.println("--- Simple Calculator Execution ---");
        System.out.println("Addition (5 + 3): " + calc.add(5, 3));
        System.out.println("Subtraction (5 - 3): " + calc.subtract(5, 3));
        System.out.println("Is 5 Positive? " + calc.isPositive(5));
        System.out.println("Is -3 Positive? " + calc.isPositive(-3));
        System.out.println("Is 0 Positive? " + calc.isPositive(0));
    }
}
