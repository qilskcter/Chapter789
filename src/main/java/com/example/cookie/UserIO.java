package com.example.cookie;

import java.io.*;
import java.util.StringTokenizer;

public class UserIO {

    public static boolean add(User user, String filepath) {
        try {
            File file = new File(filepath);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (PrintWriter out = new PrintWriter(new FileWriter(file, true))) {
                out.println(user.getEmail() + "|"
                        + user.getFirstName() + "|"
                        + user.getLastName());
            }
            return true;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static User getUser(String email, String filepath) {
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
        }
        try (BufferedReader in = new BufferedReader(new FileReader(file))) {
            String line = in.readLine();
            while (line != null) {
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() >= 3) {
                    String tokenEmail = t.nextToken();
                    if (tokenEmail.equalsIgnoreCase(email)) {
                        String firstName = t.nextToken();
                        String lastName = t.nextToken();
                        return new User(firstName, lastName, tokenEmail);
                    }
                }
                line = in.readLine();
            }
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
