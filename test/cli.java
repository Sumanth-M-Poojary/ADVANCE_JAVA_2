import java.rmi.*;
import java.util.*;
import java.rmi.registry.*;

public class cli {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            Registry r =LocateRegistry.getRegistry("localhost",3002);
            Interface obj = (Interface)r.lookup("si");
            System.out.println("Enter principal");
            double p =sc.nextDouble();
            System.out.println("Enter rate ");
            double r1= sc.nextDouble();
            System.out.println("ENter time ");
            double t= sc.nextDouble();
            System.out.println("Interest "+obj.si(p,r1,t));
        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
