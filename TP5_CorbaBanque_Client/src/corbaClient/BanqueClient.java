package corbaClient;

import corbaBanque.*;
import org.omg.CORBA.*;
import org.omg.CosNaming.*;

public class BanqueClient {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            IBanqueRemote banque = IBanqueRemoteHelper.narrow(ncRef.resolve_str("Banque"));

            System.out.println("Client connecté au serveur CORBA.");

            Compte c1 = new Compte(1, 1000);
            banque.creerCompte(c1);

            banque.verser(500, 1);
            banque.retirer(200, 1);

            Compte c = banque.getCompte(1);
            System.out.println("Compte code=" + c.code + " | solde=" + c.solde);

            System.out.println("Conversion 10€ = " + banque.conversion(10) + " DT");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
