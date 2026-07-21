package chatbot;

import util.FileManager;

import java.util.Map;

public class KnowledgeBase {

    private Map<String, String> knowledge;

    public KnowledgeBase() {

        knowledge = FileManager.loadKnowledge("data/knowledge.txt");

    }

    public String getResponse(String keyword) {

        return knowledge.get(keyword.toLowerCase());

    }

    public boolean containsKeyword(String keyword) {

        return knowledge.containsKey(keyword.toLowerCase());

    }
    public void reloadKnowledge() {

    knowledge = FileManager.loadKnowledge("data/knowledge.txt");

    }

}