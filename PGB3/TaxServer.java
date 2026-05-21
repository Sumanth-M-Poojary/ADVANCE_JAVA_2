import java.rmi.registry.*;

public class TaxServer
{
    public static void main(String args[])
    {
        try
        {
            Tax t = new Tax();

            Registry r =
            LocateRegistry.createRegistry(1099);

            r.rebind("tax", t);

            System.out.println("Server Started");
        }

        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}