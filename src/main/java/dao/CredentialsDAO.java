package dao;

import com.opencsv.CSVReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import model.Credentials;
import utils.FileRegistry;

public class CredentialsDAO {
    private final String CREDENTIALS_CSV_PATH = FileRegistry.CREDENTIALS_DATABASE.getPath();
    
    public List<Credentials> getAllCredentials() {
        List<Credentials> list = new ArrayList<>();
        
        try (CSVReader reader = new CSVReader(new FileReader(CREDENTIALS_CSV_PATH))) {
            String[] data;
            reader.readNext();
            
            while((data = reader.readNext()) != null) {
                list.add(new Credentials(
                        data[0], //id
                        data[1], //username
                        data[2], //password
                        data[3] //role
                ));
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }
}
