package chatbot;

public class NLPProcessor {

    public String processInput(String input) {

        if (input == null) {
            return "";
        }

        // Convert to lowercase
        input = input.toLowerCase();

        // Remove punctuation
        input = input.replaceAll("[^a-zA-Z0-9 ]", "");

        // Remove extra spaces
        input = input.trim().replaceAll("\\s+", " ");

        return input;
    }

}