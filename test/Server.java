import java.rmi.*;
import java.rmi.registry.*;;
public class Server {
    public static void main(String[] args) {
        try {
            Interest obj =new Interest();
             Registry r= LocateRegistry.createRegistry(3002);
             r.rebind("si", obj);
             System.out.println("server started ");

        } catch (Exception e) {
            // TODO: handle exception
        }
       
    }
}
