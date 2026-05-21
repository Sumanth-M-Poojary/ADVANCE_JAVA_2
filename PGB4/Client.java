

import java.rmi.registry.*;
import java.util.*;

public class Client
{
    public static void main(String[] args)
    {
        try
        {
            Registry r = LocateRegistry.getRegistry("localhost",1099);

            Interface obj =
            (Interface) r.lookup("SI");

            Scanner sc = new Scanner(System.in);

            System.out.print("Principle: ");
            double p = sc.nextDouble();

            System.out.print("Rate: ");
            double r1 = sc.nextDouble();

            System.out.print("Time: ");
            double t = sc.nextDouble();

            System.out.println("SI = " + obj.si(p,r1,t));
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}