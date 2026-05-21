import java.rmi.*;

public interface TaxInterface extends Remote
{
    double tax(double income) throws RemoteException;
}