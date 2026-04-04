import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner myObj = new Scanner(System.in);
        
        System.out.println("Enter the first number");
        int firstNumber = myObj.nextInt();

        System.out.println("Enter the second number");
        int secondNumber = myObj.nextInt();
        myObj.nextLine();

        System.out.println("Enter the operation");
        String operation = myObj.nextLine();
        switch (operation) {
            case "+":
                System.out.println(firstNumber+secondNumber);
                break;
            case "-":
                System.out.println(firstNumber-secondNumber);
                break;
            case "*":
                System.out.println(firstNumber*secondNumber);
                break;
            case "/":
                if (secondNumber == 0) {
                    System.out.println("Undefined");
                } else {
                    System.out.println(firstNumber/secondNumber);
                }
                break;
            default:
                System.out.println("Invalid operation");
        }   
    }
}