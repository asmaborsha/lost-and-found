package fileio;

import entity.AbstractPerson;
import entity.User;
import exception.InvalidInputException;
import exception.UserAlreadyExistsException;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserFileIO {

    private static final String FILE_PATH = "users.txt";

 
    public void saveUser(AbstractPerson person) throws UserAlreadyExistsException, IOException {
        for (AbstractPerson p : getAllUsers()) {
            if (p.getUsername().equalsIgnoreCase(person.getUsername())) {
                throw new UserAlreadyExistsException("Username already taken: " + person.getUsername());
            }
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, true))) {
            writer.write(person.details());
            writer.newLine();
        }
		}
    public List<AbstractPerson> getAllUsers() throws IOException {
        List<AbstractPerson> users = new ArrayList<>();
        File file = new File(FILE_PATH);
        if (!file.exists()) return users;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split(",");
                if (p.length >= 4) {
                    String phone = p.length > 4 ? p[4] : "";
                    users.add(new User(p[0], p[1], p[2], phone));
                }
            }
        }
        return users;
    }

    public AbstractPerson login(String username, String password)
            throws InvalidInputException, IOException {
        if (username == null || username.trim().isEmpty())
            throw new InvalidInputException("Username cannot be empty.");
        if (password == null || password.trim().isEmpty())
            throw new InvalidInputException("Password cannot be empty.");
        for (AbstractPerson p : getAllUsers()) {
            if (p.getUsername().equalsIgnoreCase(username.trim())
                    && p.getPassword().equals(password.trim())) {
                return p;
            }
        }
        return null;
    }

    
    public void deleteUser(String username) throws IOException {
        List<AbstractPerson> users = getAllUsers();
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH, false))) {
            for (AbstractPerson p : users) {
                if (!p.getUsername().equalsIgnoreCase(username)) {
                    writer.write(p.toFileString());
                    writer.newLine();
                }
            }
        }
    }
}
