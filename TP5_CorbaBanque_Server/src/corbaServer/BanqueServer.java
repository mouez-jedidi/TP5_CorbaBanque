package corbaServer;

import corbaBanque.*;
import service.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;
import javax.naming.InitialContext;

public class BanqueServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);

            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            BanqueImpl banqueImpl = new BanqueImpl();

            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(banqueImpl);
            IBanqueRemote href = IBanqueRemoteHelper.narrow(ref);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            ncRef.rebind(ncRef.to_name("Banque"), href);

            System.out.println("Serveur CORBA prêt et en attente...");
            orb.run();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
