import java.util.Scanner;

public class conditions {

    // if \ eles \ eles if \ if eles if \\

    public static void main(String args[]){
        Scanner reader = new Scanner(System.in);

        int num = 0;

        System.out.print("Enter number: ");
        num = reader.nextInt();
        
        if (num > 10 ){
            System.out.println("the number greater than 10 ");

        }else if(num == 10) {
            System.out.println("the number equl 10 ");


        }else{
            System.out.println("the number less than 10 ");
            
        }
        if (num > 0){
            System.out.println("also is positive ");
        }else{
            System.out.println("also is negtive ");
            

        reader.close();
        }
        
    }
}
