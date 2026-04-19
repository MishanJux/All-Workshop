public class BankAccount
{
    String accNo;
    String name;
    double bal;
    
    //deposit money
    public void deposit(double x){
        bal=bal+x;
        System.out.println(x+" added");
        System.out.println("balance now rs "+bal);
    }
    
    //withdraw money
    public void withdraw(double x){
        
        if(x>bal){
            System.out.println("u dont have enough money");
            System.out.println("ur balance is only rs "+bal);
        }
        
        else{
            bal=bal-x;
            System.out.println(x+" taken out");
            System.out.println("balance now rs "+bal);
        }
    }
    
    //show balance
    public void showBal(){
        System.out.println("acc no- "+accNo);
        System.out.println("name- "+name);
        System.out.println("balance- rs "+bal);
    }
}