package server;

import jakarta.jws.WebService;
import model.Compte;

import java.util.ArrayList;
import java.util.List;

@WebService(endpointInterface = "server.BanqueService")
public class BanqueServiceImpl implements BanqueService {

    @Override
    public double convertirEuroToDH(double montant) {
        return montant * 11;
    }

    @Override
    public Compte consulterCompte(String id) {
        return new Compte(id, "Client " + id, 93000);
    }

    @Override
    public List<Compte> listComptes() {
        List<Compte> comptes = new ArrayList<>();
        comptes.add(new Compte("C1", "HAFSA", 14000));
        comptes.add(new Compte("C2", "AYMAN", 88000));
        return comptes;
    }
}
