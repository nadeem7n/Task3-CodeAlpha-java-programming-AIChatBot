package chatbot;

import util.FileManager;

public class ChatBot {

    private NLPProcessor nlpProcessor;
    private ResponseGenerator responseGenerator;

    public ChatBot() {
        nlpProcessor = new NLPProcessor();
        responseGenerator = new ResponseGenerator();
    }

    public String chat(String message) {

        if (message == null || message.trim().isEmpty()) {
            return "Please enter a message.";
        }

        String processed = nlpProcessor.processInput(message);

        return responseGenerator.generateResponse(processed);
    }

    public void learn(String keyword, String answer) {

        FileManager.addKnowledge(keyword, answer);

        responseGenerator = new ResponseGenerator();

    }

}