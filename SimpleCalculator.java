import java.util.Scanner;
public class SimpleCalculator {
    public static void main(String ages[]){
        Scanner reader = new Scanner(System.in);
        double n1,n2;
        int choice; 

        System.out.println("hello in my first simple calculator please choose operation:");
        System.out.printf("1. Addition%n");
        System.out.printf("2. Subtraction%n");
        System.out.printf("3. Multiplication%n");
        System.out.printf("4. Division%n");
        System.out.printf("your chooes: ");

        choice = reader.nextInt();

        switch (choice){
            case 1:
                System.out.printf("please enter two numbers to adding:%n");
                System.out.printf("first number: ");
                n1 = reader.nextDouble();
                System.out.printf("second number: ");
                n2 = reader.nextDouble();
                System.out.printf("Result : "+ (n1+n2));
                break;
                
            case 2:
                System.out.printf("please enter two numbers to subtract:%n");
                System.out.printf("first number: ");
                n1 = reader.nextDouble();
                System.out.printf("second number: ");
                n2 = reader.nextDouble();
                System.out.printf("Result : "+ (n1-n2));
                break;

            case 3:
                System.out.printf("please enter two numbers to multiplying:%n");
                System.out.printf("first number: ");
                n1 = reader.nextDouble();
                System.out.printf("second number: ");
                n2 = reader.nextDouble();
                System.out.printf("Result : "+ (n1*n2));
                break;

            case 4:
                System.out.printf("please enter two numbers to Division:%n");
                System.out.printf("first number: ");
                n1 = reader.nextDouble();
                System.out.printf("second number: ");
                n2 = reader.nextDouble();
                if (n2 == 0){
                    System.out.print("Cannot divide by zero");
                }else{
                    System.out.printf("Result : "+ (n1/n2));
                }    
                break;

                default:
                    System.out.print("invalid input");
        }
        reader.close();
    }
}
