package org.example;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
public class FileManager {
    private static final String FILE_NAME = "users.txt";
    public static void saveUser(String username, String password, String email) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(username + "|" + password + "|" + email);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Error saving user: " + e.getMessage());
        }
    }
    public static boolean checkLogin(String username, String password) {
        List<String[]> users = readAllUsers();

        for (String[] user : users) {
            if (user[0].equals(username) && user[1].equals(password)) {
                return true;
            }
        }
        return false;
    }
 static boolean usernameExists(String username) {
        List<String[]> users = readAllUsers();

        for (String[] user : users) {
            if (user[0].equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }
    private static List<String[]> readAllUsers() {
        List<String[]> users = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                String[] parts = line.split("\\|");
                if (parts.length == 3) {
                    users.add(parts);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading users file: " + e.getMessage());
        }
        return users;
    }
}