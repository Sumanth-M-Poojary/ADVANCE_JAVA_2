
import java.rmi.*;

public interface Interface extends Remote
{
    double si(double p, double r, double t) throws RemoteException;
}