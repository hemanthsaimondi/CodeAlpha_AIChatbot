import java.util.List;

/** One question/answer pair in the chatbot's knowledge base. */
public class FaqEntry {
    private final String question;
    private final String answer;
    private final List<String> tokens;

    /** keywords are extra words/synonyms that help matching but are not shown to the user. */
    public FaqEntry(String question, String keywords, String answer) {
        this.question = question;
        this.answer = answer;
        this.tokens = TextProcessor.process(question + " " + keywords);
    }

    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public List<String> getTokens() { return tokens; }
}
