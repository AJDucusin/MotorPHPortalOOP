package Models;

import Interface.CredentialsRepository;


public class Credentials implements CredentialsRepository{
    
    // Fields
    private String username;
    private String password;
    
    // Constructor
    public Credentials(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    @Override
    public void createCredentials() {
        
    }
    
    @Override
    public void updateCredentials() {
        
    }
    
    @Override
    public void deleteCredentials() {
        
    }
    
}
