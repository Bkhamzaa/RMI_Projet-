import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ServerApp {
    public static void main(String[] args) {
        try {
            // Démarre le registry sur le port 1099
            Registry registry = LocateRegistry.createRegistry(1099);

            // Crée l'objet distant
            CurrencyConverter converter = new CurrencyConverterImpl();

            // Publie l'objet dans le registry
            registry.rebind("converter", converter);

            System.out.println("Serveur RMI prêt...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
