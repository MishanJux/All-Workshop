import java.util.Scanner;

public class FixedDepositNIB
{
    public static void main(String[]args)
    {
     Scanner sc=new Scanner(System.in);
     
     //fd calculator for nib bank
     //by student
     
     System.out.println("NIB FD calculator ");
     System.out.println(" ");
     
     System.out.print("enter how much money you want to deposit: ");
     double principal = sc.nextDouble();
     
     //checking min condition
     if(principal<1000){
         System.out.println("sorry u cant deposit less than 1000");
         System.out.println("exiting..");
         return;
     }
     
     System.out.print("enter years u want to keep (1 to 5 only): ");
     int yr=sc.nextInt();
     
     //check max year
     if(yr>5){
         System.out.println("cant keep more than 5 years");
         return;
     }
     if(yr<1){
         System.out.println("atleast 1 year needed");
         return;
     }
     
     System.out.println(" ");
     System.out.println("showing result for all rates 8 to 12 percent");
     System.out.println(" ");
     
     //calculating for rate 8
     double r8 = 8.0/12/100;
     double amt8 = principal;
     for(int i=0;i<yr*12;i++) amt8 = amt8*(1+r8);
     double fee8 = amt8*0.005;
     System.out.println("at 8% maturity= "+amt8+" fee= "+fee8+" u get= "+(amt8-fee8));
     
     //calculating for rate 9
     double r9 = 9.0/12/100;
     double amt9 = principal;
     for(int i=0;i<yr*12;i++) amt9 = amt9*(1+r9);
     double fee9 = amt9*0.005;
     System.out.println("at 9% maturity= "+amt9+" fee= "+fee9+" u get= "+(amt9-fee9));
     
     //calculating for rate 10
     double r10 = 10.0/12/100;
     double amt10 = principal;
     for(int i=0;i<yr*12;i++) amt10 = amt10*(1+r10);
     double fee10 = amt10*0.005;
     System.out.println("at 10% maturity= "+amt10+" fee= "+fee10+" u get= "+(amt10-fee10));
     
     //calculating for rate 11
     double r11 = 11.0/12/100;
     double amt11 = principal;
     for(int i=0;i<yr*12;i++) amt11 = amt11*(1+r11);
     double fee11 = amt11*0.005;
     System.out.println("at 11% maturity= "+amt11+" fee= "+fee11+" u get= "+(amt11-fee11));
     
     //calculating for rate 12
     double r12 = 12.0/12/100;
     double amt12 = principal;
     for(int i=0;i<yr*12;i++) amt12 = amt12*(1+r12);
     double fee12 = amt12*0.005;
     System.out.println("at 12% maturity= "+amt12+" fee= "+fee12+" u get= "+(amt12-fee12));
     
     System.out.println(" ");
     System.out.println("done");
    }
}