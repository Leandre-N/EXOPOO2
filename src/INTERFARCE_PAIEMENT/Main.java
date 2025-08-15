package INTERFARCE_PAIEMENT;

import java.util.ArrayList;
import java.util.List;

public class MainINTERFARCE_PAIEMENT {

	public static void main(String[] args) {
		List<Paiement> paiements = new ArrayList<>();
        paiements.add(new PaiementCarte("1234-5678-9876-5432"));
        paiements.add(new PaiementPaypal("client@example.com"));
        for (Paiement p : paiements) {
            p.effectuerPaiement(50.0);
        }

	}

}
