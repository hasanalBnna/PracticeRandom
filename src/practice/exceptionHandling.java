package practice;
import java.util.Scanner;
public class exceptionHandling {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Enter your Name: ");
        String name = sc.nextLine();

        boolean ageValid=false;
        while(!ageValid){
            try{
                System.out.println("Enter Your Age: ");
                int age = sc.nextInt();
                ageValid=true;
            }catch(Exception e){
                System.out.println("enter the correct format.");
                sc.nextLine();
            }
        }

        boolean gpaValid=false;
        while(!gpaValid){
            try{
                System.out.println("Enter your GPA: ");
                double gpa= sc.nextDouble();
                gpaValid=true;
            }catch(Exception e){
                System.out.println("enter the correct format.");
                sc.nextLine();
            }
        }




        sc.close();


    }
}
