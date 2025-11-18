import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ClientApp {
    public static void main(String[] args) {
        try {
            // Connexion au registry du serveur
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            // Récupération du stub
            CurrencyConverter converter = (CurrencyConverter) registry.lookup("converter");

            // Appel distant
            double montantTND = 100;
            double resultat = converter.toEuro(montantTND);

            System.out.println(montantTND + " TND = " + resultat + " EUR");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
