package util;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileManager {

    public static Map<String, String> loadKnowledge(String filePath) {

        Map<String, String> knowledge = new HashMap<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.isEmpty())
                    continue;

                if (!line.contains("="))
                    continue;

                String[] parts = line.split("=", 2);

                knowledge.put(parts[0].toLowerCase(), parts[1]);

            }

        } catch (IOException e) {

            System.out.println("Knowledge file not found.");

        }

        return knowledge;

    }
    public static void saveChat(String sender, String message) {

    try (BufferedWriter writer =
            new BufferedWriter(new FileWriter("chat_history.txt", true))) {

        writer.write(sender + ": " + message);
        writer.newLine();

    } catch (IOException e) {

        e.printStackTrace();

    }

}

public static void addSeparator() {

    try (BufferedWriter writer =
            new BufferedWriter(new FileWriter("chat_history.txt", true))) {

        writer.newLine();
        writer.write("==============================================");
        writer.newLine();

    } catch (IOException e) {

        e.printStackTrace();

    }

    }
    public static void addKnowledge(String keyword, String response) {

    try (BufferedWriter writer =
            new BufferedWriter(new FileWriter("data/knowledge.txt", true))) {

        writer.newLine();
        writer.write(keyword.toLowerCase() + "=" + response);

    } catch (IOException e) {

        e.printStackTrace();

    }

}

}