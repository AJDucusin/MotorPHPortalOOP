package service;

import dao.CredentialsDAO;
import java.util.List;
import model.Credentials;

public class AuthService {
    private CredentialsDAO credentialsDAO;
    
    public AuthService() {
        this.credentialsDAO = new CredentialsDAO();
    }
    
    public Credentials login(String username, String password) {
        List<Credentials> allCredentials = credentialsDAO.getAllCredentials();
        for (int i = 0; i < allCredentials.size(); i++) {
            Credentials credentials = allCredentials.get(i);
            if (credentials.getUsername().equals(username) && credentials.getPassword().equals(password)) {
                return credentials;
            }
        }
        return null;
    }
}