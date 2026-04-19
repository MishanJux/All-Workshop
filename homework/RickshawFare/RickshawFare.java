import java.util.Scanner;

public class RickshawFare
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        
        System.out.println("Rickshaw Fare Calculator");
        System.out.println(" ");
        
        System.out.print("how much km: ");
        double d=sc.nextDouble();
        
        System.out.print("how much time in min: ");
        double t=sc.nextDouble();
        
        System.out.print("are u local (1=yes 0=no): ");
        int l=sc.nextInt();
        
        System.out.print("is it night time (1=yes 0=no): ");
        int n=sc.nextInt();
        
        //fare rules
        //base 50
        //30 per km 
        //2 per minute
        
        double f=50+d*30+t*2;
        
        //local discount using ternary
        f=(l==1)?f-(f*0.1):f;
        
        //night extra using ternary
        f=(n==1)?f+(f*0.2):f;
        
        int finalFare=(int)f;
        
        System.out.println(" ");
        System.out.println("Rs. "+finalFare);
    }
}