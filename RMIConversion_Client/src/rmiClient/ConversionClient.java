package rmiClient;

import rmiService.IConversion;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);
            IConversion conversionService = (IConversion) registry.lookup("ConversionService");
            double resultat = conversionService.convertirMontant(500);
            System.out.println("500 euros = " + resultat + " dinars");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}