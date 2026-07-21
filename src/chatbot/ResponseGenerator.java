package chatbot;

public class ResponseGenerator {

    private KnowledgeBase knowledgeBase;

    public ResponseGenerator() {
        knowledgeBase = new KnowledgeBase();
    }

    public String generateResponse(String processedInput) {

        String[] words = processedInput.split(" ");

        for (String word : words) {

            if (knowledgeBase.containsKeyword(word)) {
                return knowledgeBase.getResponse(word);
            }

        }

        return "Sorry, I don't understand your question yet.";
    }
}