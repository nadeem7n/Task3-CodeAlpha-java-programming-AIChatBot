import gui.ChatWindow;

import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            ChatWindow window = new ChatWindow();

            window.setVisible(true);

        });

    }

}