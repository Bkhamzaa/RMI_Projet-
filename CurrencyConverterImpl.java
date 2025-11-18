import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class CurrencyConverterImpl extends UnicastRemoteObject implements CurrencyConverter {

    // Constructeur obligatoire
    protected CurrencyConverterImpl() throws RemoteException {
        super();
    }

    @Override
    public double toEuro(double montant) throws RemoteException {
        double taux = 3.2; // Exemple : 1€ = 3.2 TND
        return montant / taux;
    }
}
