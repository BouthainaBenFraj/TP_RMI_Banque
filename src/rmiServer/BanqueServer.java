package rmiServer;

import rmiService.BanqueImpl;
import rmiService.IBanque;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class BanqueServer {

    public static void main(String[] args) {
        try {
            // Configuration JNDI
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");

            Context context = new InitialContext(env);

            // Création de l'objet distant
            IBanque banque = new BanqueImpl();

            // Binding via JNDI
            context.rebind("rmiBanque", banque);

            System.out.println("Serveur RMI Banque démarré avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

