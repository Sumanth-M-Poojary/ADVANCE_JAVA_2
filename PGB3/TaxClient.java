import java.rmi.registry.*;
import java.util.*;

public class TaxClient
{
    public static void main(String args[])
    {
   
        try
        {
            Registry r =
            LocateRegistry.getRegistry("localhost",1099);

            TaxInterface t =
            (TaxInterface)r.lookup("tax");

            Scanner sc = new Scanner(System.in);
            
            char ch;

            do
            {
                System.out.print("Enter Income: ");

                double income = sc.nextDouble();

                System.out.println("Tax = " + t.tax(income));

                System.out.print("Continue? (y/n): ");

                ch = sc.next().charAt(0);

            } while(ch == 'y' || ch == 'Y');
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}