import java.util.Scanner;
public class RCLCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter 1st number: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("Enter 2nd number: ");
            int b = Integer.parseInt(sc.nextLine());

            System.out.print("Enter operator (+, -, *, /): ");
            String op = sc.nextLine();

            int result = 0;
            switch (op) {
                case "+": result = a + b; break;
                case "-": result = a - b; break;
                case "*": result = a * b; break;
                case "/": result = a / b; break;
                
            }
            System.out.println("Result: " + result);
        } 
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numbers.");
        } 
        catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } 
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } 
        finally {
            System.out.println("Calculation finished.");
        }

        sc.close();
    }
}
