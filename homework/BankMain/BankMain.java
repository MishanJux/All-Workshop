public class BankMain
{
    public static void main(String[] args)
    {
        //making first account
        BankAccount a1=new BankAccount();
        a1.accNo="NIC001";
        a1.name="Ram Bahadur";
        a1.bal=5000;
        
        //making second account
        BankAccount a2=new BankAccount();
        a2.accNo="NIC002";
        a2.name="Sita Devi";
        a2.bal=10000;
        
        //showing both first
        System.out.println("account 1 info");
        a1.showBal();
        
        System.out.println(" ");
        
        System.out.println("account 2 info");
        a2.showBal();
        
        System.out.println(" ");
        
        //doing operations on acc1
        System.out.println("doing stuff on acc 1");
        a1.deposit(2000);
        a1.withdraw(1000);
        
        System.out.println(" ");
        
        //doing operations on acc2
        System.out.println("doing stuff on acc 2");
        a2.deposit(5000);
        a2.withdraw(3000);
        
        System.out.println(" ");
        System.out.println("===final balances===");
        a1.showBal();
        System.out.println(" ");
        a2.showBal();
    }
}