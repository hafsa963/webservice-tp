package server;

import jakarta.xml.ws.Endpoint;
import server.BanqueServiceImpl;

public class Serveur {

    public static void main(String[] args) {

            String url = "http://localhost:8888/bank";
            Endpoint.publish(url, new BanqueServiceImpl());
            System.out.println("Service en ligne: " + url + "?wsdl");

    }
}
