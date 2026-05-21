

import java.rmi.*;
import java.rmi.server.*;

public class Interest extends UnicastRemoteObject implements Interface
{
    public Interest() throws RemoteException {}

    public double si(double p, double r, double t)
    {
        return (p * r * t) / 100;
    }
}