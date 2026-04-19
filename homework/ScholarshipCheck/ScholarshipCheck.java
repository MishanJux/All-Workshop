import java.util.Scanner;

public class ScholarshipCheck
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        
        System.out.print("enter gpa (0.0 - 4.0): ");
        double g=sc.nextDouble();
        
        //check input first
        if(g<0){
            System.out.println("error gpa cant be negetive");
            return;
        }
        if(g>4){
            System.out.println("error gpa cant be more then 4");
            return;
        }
        
        //scholarship logic
        //above 3.8 full scholar
        //above 3.5 half scholar
        //above 3.0 partial
        //less than that not eligible
        
        if(g>=3.8){
            System.out.println("congrats u got FULL scholarship");
        }
        else if(g>=3.5){
            System.out.println("u got 50% scholarship");
        }
        else if(g>=3.0){
            System.out.println("u got 25% partial scholarship");
        }
        else{
            System.out.println("sorry u are not eligible for scholarship");
            System.out.println("need atleast 3.0 gpa");
        }
    }
}