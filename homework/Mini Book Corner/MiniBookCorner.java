public class MiniBookCorner
{
    public static void main(String[] args)
    {
        //mini book corner program
        
        String categories[] = {"Fiction","Nepali"};
        
        String titles[][] = new String[2][1];
        double prices[][] = new double[2][1];
        
        //fiction book
        titles[0][0]="Asahamati - 5";
        prices[0][0]=750.0;
        
        //nepali book
        titles[1][0]="Muna Madan";
        prices[1][0]=450.0;
        
        //printing everything
        System.out.println("====Book Corner====");
        
        System.out.println("Category: "+categories[0]);
        System.out.println("  Title: "+titles[0][0]);
        System.out.println("  Price: Rs."+prices[0][0]);
        
        System.out.println(" ");
        
        System.out.println("Category: "+categories[1]);
        System.out.println("  Title: "+titles[1][0]);
        System.out.println("  Price: Rs."+prices[1][0]);
    }
}