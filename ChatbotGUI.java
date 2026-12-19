import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.BorderFactory;
import java.awt.BorderLayout;
import java.awt.Font;

/** Swing chat window for real-time interaction with the bot. */
public class ChatbotGUI extends JFrame {
    private final JTextArea chatArea = new JTextArea();
    private final JTextField inputField = new JTextField();
    private final JButton sendButton = new JButton("Send");
    private final ChatBot bot;

    public ChatbotGUI(ChatBot bot) {
        super("CodeAlpha Internship Assistant");
        this.bot = bot;

        chatArea.setEditable(false);
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        chatArea.setMargin(new java.awt.Insets(8, 8, 8, 8));

        inputField.setFont(new Font("SansSerif", Font.PLAIN, 14));

        JPanel inputPanel = new JPanel(new BorderLayout(6, 0));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(6, 6, 6, 6));
        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        setLayout(new BorderLayout());
        add(new JScrollPane(chatArea), BorderLayout.CENTER);
        add(inputPanel, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> send());
        inputField.addActionListener(e -> send());

        setSize(560, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        appendBot(bot.greeting());
        inputField.requestFocusInWindow();
    }

    private void send() {
        String text = inputField.getText().trim();
        if (text.isEmpty()) return;
        chatArea.append("You: " + text + "\n\n");
        inputField.setText("");

        String reply = bot.respond(text);
        boolean exit = bot.isExit(text);
        // Short delay so the reply feels like a real conversation.
        Timer timer = new Timer(400, e -> {
            appendBot(reply);
            if (exit) dispose();
        });
        timer.setRepeats(false);
        timer.start();
    }

    private void appendBot(String message) {
        chatArea.append("Bot: " + message + "\n\n");
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }
}
