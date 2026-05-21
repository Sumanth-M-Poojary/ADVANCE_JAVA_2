import java.rmi.*;
import java.rmi.server.*;

public class Tax extends UnicastRemoteObject implements TaxInterface
{
    Tax() throws RemoteException
    {
        super();
    }

    public double tax(double income)
    {
        if(income <= 300000)
            return 0;

        else if(income <= 600000)
            return income * 0.05;

        else if(income <= 900000)
            return income * 0.10;

        else if(income <= 1200000)
            return income * 0.15;

        else if(income <= 1500000)
            return income * 0.20;

        else
            return income * 0.30;
    }
}