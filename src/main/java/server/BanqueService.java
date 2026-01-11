package server;


import model.Compte;
import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import java.util.List;

import java.util.List;

@WebService
public interface BanqueService {

    @WebMethod
    double convertirEuroToDH(double montant);

    @WebMethod
    Compte consulterCompte(String id);

    @WebMethod
    List<Compte> listComptes();



}
