
import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class Interest  extends UnicastRemoteObject implements Interface{
    public Interest()throws RemoteException{
        super();
    }
    public double si(double p,double t,double r){
        return (p*r*t)/100;
    }
}
