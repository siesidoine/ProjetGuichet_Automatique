package services;

import models.Client;
import java.util.List;

public class AuthService {

    public Client login(List<Client> clients, int code, String nip) {

        for (Client c : clients) {
            if (c.authentifier(code, nip)) {
                return c;
            }
        }
        return null;
    }
}