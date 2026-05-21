

import java.rmi.registry.*;

public class InterestServer
{
    public static void main(String[] args)
    {
        try
        {
            Interest obj = new Interest();

            Registry r = LocateRegistry.createRegistry(1099);

            r.rebind("SI", obj);

            System.out.println("Server Started");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}