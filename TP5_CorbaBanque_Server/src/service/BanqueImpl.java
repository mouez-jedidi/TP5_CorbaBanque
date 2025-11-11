package service;

import corbaBanque.*;
import java.util.*;

public class BanqueImpl extends IBanqueRemotePOA {

    private List<Compte> comptes = new ArrayList<>();

    @Override
    public void creerCompte(Compte cpte) {
        comptes.add(cpte);
        System.out.println("Compte créé : code=" + cpte.code + ", solde=" + cpte.solde);
    }

    @Override
    public void verser(float mt, int code) {
        for (Compte c : comptes) {
            if (c.code == code) {
                c.solde += mt;
                System.out.println("Versement : " + mt + " au compte " + code);
                return;
            }
        }
        System.out.println("Compte introuvable !");
    }

    @Override
    public void retirer(float mt, int code) { 
        for (Compte c : comptes) {
            if (c.code == code) {
                if (c.solde >= mt) c.solde -= mt;
                else System.out.println("Solde insuffisant !");
                return;
            }
        }
        System.out.println("Compte introuvable !");
    }

    @Override
    public Compte getCompte(int code) { 
        for (Compte c : comptes) {
            if (c.code == code)
                return c;
        }
        System.out.println("Compte introuvable !");
        return null;
    }

    @Override
    public Compte[] getComptes() {
        return comptes.toArray(new Compte[0]);
    }

    @Override
    public double conversion(float mt) {
        return mt * 3.4; 
    }
}
