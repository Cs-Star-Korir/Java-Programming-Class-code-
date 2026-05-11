import java.rmi.Remote;
import java.rmi.RemoteException;

//Creating a remote interface for our application 
public interface Hello extends Remote {
 void printMsg() throws RemoteException;
}