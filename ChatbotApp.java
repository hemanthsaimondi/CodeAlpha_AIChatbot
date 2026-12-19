import java.awt.GraphicsEnvironment;
import java.util.Scanner;
import javax.swing.SwingUtilities;

/**
 * Entry point. Opens the GUI by default.
 * Run "java ChatbotApp console" for the text-based version.
 */
public class ChatbotApp {
    public static void main(String[] args) {
        ChatBot bot = new ChatBot(KnowledgeBase.load());
        boolean console = (args.length > 0 && args[0].equalsIgnoreCase("console"))
                || GraphicsEnvironment.isHeadless();
        if (console) {
            runConsole(bot);
        } else {
            SwingUtilities.invokeLater(() -> new ChatbotGUI(bot).setVisible(true));
        }
    }

    private static void runConsole(ChatBot bot) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Bot: " + bot.greeting());
        while (true) {
            System.out.print("You: ");
            if (!scanner.hasNextLine()) break;
            String input = scanner.nextLine();
            System.out.println("Bot: " + bot.respond(input));
            if (bot.isExit(input)) break;
        }
    }
}
