import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CurrencyConverter extends Remote {
    double toEuro(double montant) throws RemoteException;
}
