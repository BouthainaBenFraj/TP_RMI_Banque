package rmiClient;

import rmiService.IBanque;
import metier.Compte;

import javax.naming.Context;
import javax.naming.InitialContext;
import java.util.Hashtable;

public class BanqueClient {

    public static void main(String[] args) {
        try {
            // Configuration JNDI
            Hashtable<String, String> env = new Hashtable<>();
            env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.rmi.registry.RegistryContextFactory");
            env.put(Context.PROVIDER_URL, "rmi://localhost:1099");

            Context context = new InitialContext(env);

            // Lookup de l'objet distant
            IBanque banque = (IBanque) context.lookup("rmiBanque");

            // Création d'un compte
            Compte c1 = new Compte(1001, 5000);
            System.out.println(banque.creerCompte(c1));

            // Consultation d'un compte
            System.out.println(banque.getInfoCompte(1001));

            // Test d'un compte inexistant
            System.out.println(banque.getInfoCompte(9999));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
