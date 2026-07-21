package gui;

import chatbot.ChatBot;
import util.FileManager;

import javax.swing.*;
import java.awt.*;

public class ChatWindow extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private ChatBot bot;

    // Learning Mode Variables
    private boolean learningMode = false;
    private String pendingQuestion = "";

    public ChatWindow() {

        FileManager.addSeparator();

        bot = new ChatBot();

        initializeComponents();

        setupWindow();

        registerEvents();
    }

    private void initializeComponents() {

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFocusable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        chatArea.setMargin(new Insets(10,10,10,10));

        inputField = new JTextField();
        inputField.setFont(new Font("Segoe UI", Font.PLAIN,15));

        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Segoe UI",Font.BOLD,15));

    }

    private void setupWindow(){

        setTitle("AI ChatBot");

        setSize(750,550);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout());

        JScrollPane scrollPane = new JScrollPane(chatArea);

        JPanel bottom = new JPanel(new BorderLayout(10,10));

        bottom.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        bottom.add(inputField,BorderLayout.CENTER);

        bottom.add(sendButton,BorderLayout.EAST);

        add(scrollPane,BorderLayout.CENTER);

        add(bottom,BorderLayout.SOUTH);

        chatArea.append("🤖 Bot : Hello Nadeem!\n");
        chatArea.append("🤖 Bot : Welcome to AI ChatBot.\n\n");

        SwingUtilities.invokeLater(() ->
                inputField.requestFocusInWindow());

    }

    private void registerEvents(){

        sendButton.addActionListener(e->sendMessage());

        inputField.addActionListener(e->sendMessage());

    }

    private void sendMessage(){

        String message=inputField.getText().trim();

        if(message.isEmpty())
            return;

        chatArea.append("👤 You : "+message+"\n");
        FileManager.saveChat("You",message);

        if(learningMode){

            bot.learn(pendingQuestion,message);

            chatArea.append("🤖 Bot : Thank you! I learned something new.\n\n");
            FileManager.saveChat("Bot","Thank you! I learned something new.");

            learningMode=false;
            pendingQuestion="";

            inputField.setText("");
            inputField.requestFocusInWindow();

            return;

        }

        String response=bot.chat(message);

        if(response.equals("Sorry, I don't understand your question yet.")){

            learningMode=true;

            String[] words = message.toLowerCase().split("\\s+");

            pendingQuestion = words[words.length - 1];

            response="I don't know this yet.\nPlease teach me by typing the correct answer.";

        }

        chatArea.append("🤖 Bot : "+response+"\n\n");

        FileManager.saveChat("Bot",response);

        inputField.setText("");

        inputField.requestFocusInWindow();

        chatArea.setCaretPosition(chatArea.getDocument().getLength());

    }

}