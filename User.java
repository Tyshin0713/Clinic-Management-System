package nurse;

import java.util.Scanner;
import java.io.File;
import java.io.IOException;
public class User {
    protected String userID;
    protected String name;
    protected String password;
    protected String role;

    public User(String userID, String name, String password, String role) {
    this.userID = userID;
    this.name = name;
    this.password = password;
    this.role = role;
}
    
    public boolean login() throws IOException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter User ID: ");
        String enteredID = sc.nextLine();

        System.out.print("Enter Password: ");
        String enteredPassword = sc.nextLine();

        try {
            File file = new File("Credentials.txt");
            Scanner fileScanner = new Scanner(file);

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");

                if (parts[0].equals(enteredID) && parts[2].equals(enteredPassword)) {
                    this.userID = parts[0];
                    this.name = parts[1];
                    this.password = parts[2];
                    System.out.println("Welcome, " + this.name + "!");
                    fileScanner.close();
                    return true;
                }
            }
            fileScanner.close();

        } 
        catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        System.out.println("Invalid ID or password.");
        return false;
    }
    
    public boolean loginWithCredentials(String enteredID, String enteredPassword) {
        try {
            File file = new File("Credentials.txt");
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(",");
                if (parts[0].equals(enteredID) && parts[2].equals(enteredPassword)) {
                    this.userID = parts[0];
                    this.name = parts[1];
                    this.password = parts[2];
                    this.role = parts[3];
                    fileScanner.close();
                    return true;
                }
            }
            fileScanner.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return false;
    }
}