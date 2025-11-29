package rmiService;

import metier.Compte;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.HashMap;
import java.util.Map;

public class BanqueImpl extends UnicastRemoteObject implements IBanque {

    private Map<Integer, Compte> comptes;

    public BanqueImpl() throws RemoteException {
        comptes = new HashMap<>();
    }

    @Override
    public String creerCompte(Compte c) throws RemoteException {
        if(comptes.containsKey(c.getCode())) {
            return "Le compte existe déjà !";
        }
        comptes.put(c.getCode(), c);
        return "Compte créé avec succès : " + c;
    }

    @Override
    public String getInfoCompte(int code) throws RemoteException {
        Compte c = comptes.get(code);
        if(c == null) return "Compte introuvable !";
        return c.toString();
    }
}
