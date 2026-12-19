import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.regex.Pattern;

/**
 * Hybrid chatbot: simple rule-based intents (greetings, thanks, help) plus an NLP retrieval model.
 * FAQ matching uses TF-IDF vectors and cosine similarity.
 */
public class ChatBot {
    private static final double CONFIDENT = 0.45;
    private static final double MAYBE = 0.25;

    private static final Pattern GREETING = Pattern.compile("^(hi|hello|hey|hola|good (morning|afternoon|evening)).*");
    private static final Pattern THANKS = Pattern.compile(".*\\b(thanks|thank you|thx)\\b.*");
    private static final Pattern BYE = Pattern.compile("^(bye|goodbye|exit|quit|see you).*");
    private static final Pattern HOW_ARE_YOU = Pattern.compile(".*how are you.*");
    private static final Pattern WHO_ARE_YOU = Pattern.compile(".*(who are you|your name|what are you).*");

    private final List<FaqEntry> entries;
    private final Map<String, Double> idf = new HashMap<>();
    private final Map<FaqEntry, Map<String, Double>> vectors = new HashMap<>();
    private final Random random = new Random();

    public ChatBot(List<FaqEntry> entries) {
        this.entries = entries;
        computeIdf();
        for (FaqEntry e : entries) {
            vectors.put(e, vectorize(e.getTokens()));
        }
    }

    public String greeting() {
        return "Hi! I'm the CodeAlpha Internship Assistant. Ask me about the Java internship tasks, "
                + "certificate rules, submission steps, or Java basics. Type 'help' to see examples.";
    }

    public boolean isExit(String input) {
        return input != null && BYE.matcher(input.toLowerCase().trim()).matches();
    }

    public String respond(String input) {
        if (input == null || input.isBlank()) {
            return "Please type a question and I'll try to help.";
        }
        String text = input.toLowerCase().trim();
        String intentReply = matchIntent(text);
        if (intentReply != null) return intentReply;

        // Ignore a leading greeting in longer messages, e.g. "hi, what are the tasks?"
        String question = input.replaceFirst("(?i)^\\s*(hi|hello|hey|hola)\\b[,!. ]*", "");
        List<String> tokens = TextProcessor.process(question);
        if (tokens.isEmpty()) return fallback();

        Map<String, Double> queryVector = vectorize(tokens);
        FaqEntry best = null;
        double bestScore = 0;
        for (FaqEntry e : entries) {
            double score = score(tokens, queryVector, e);
            if (score > bestScore) {
                bestScore = score;
                best = e;
            }
        }
        if (best != null && bestScore >= CONFIDENT) return best.getAnswer();
        if (best != null && bestScore >= MAYBE) {
            return "I'm not completely sure. Did you mean: \"" + best.getQuestion()
                    + "\"? Try rephrasing with more detail, or type 'help'.";
        }
        return fallback();
    }

    // ---------- Rule-based intents (only for short messages) ----------

    private String matchIntent(String text) {
        int words = text.split("\\s+").length;
        if (text.equals("help") || text.equals("topics") || text.equals("menu")) return helpText();
        if (words <= 4) {
            if (BYE.matcher(text).matches()) return "Goodbye! Good luck with your internship tasks!";
            if (HOW_ARE_YOU.matcher(text).matches()) return "I'm doing great, thanks for asking! How can I help you?";
            if (WHO_ARE_YOU.matcher(text).matches()) {
                return "I'm a Java chatbot built for CodeAlpha Task 3. I use NLP (tokenizing, stemming and "
                        + "TF-IDF similarity) to answer frequently asked questions.";
            }
            if (THANKS.matcher(text).matches()) return pick("You're welcome!", "Happy to help!", "Anytime!");
            if (GREETING.matcher(text).matches()) {
                return pick("Hello! How can I help you today?", "Hi there! Ask me anything about the internship.",
                        "Hey! What would you like to know?");
            }
        }
        return null;
    }

    private String helpText() {
        return "You can ask things like:\n" 
                + "  - What are the Java tasks I can choose from?\n"
                + "  - How many tasks do I need for the certificate?\n"
                + "  - How do I submit my task?\n"
                + "  - Will I get a stipend?\n"
                + "  - How can I contact CodeAlpha?\n"
                + "  - What is the difference between JDK and JRE?\n"
                + "  - What are the four pillars of OOP?";
    }

    private String fallback() {
        return "Sorry, I don't know the answer to that yet. Try asking about the internship tasks, certificate, "
                + "submission, stipend, contact details or Java basics, or type 'help'.";
    }

    private String pick(String... options) {
        return options[random.nextInt(options.length)];
    }

    // ---------- TF-IDF + cosine similarity ----------

    private void computeIdf() {
        Map<String, Integer> docFreq = new HashMap<>();
        for (FaqEntry e : entries) {
            for (String term : new java.util.HashSet<>(e.getTokens())) {
                docFreq.merge(term, 1, Integer::sum);
            }
        }
        int n = entries.size();
        for (Map.Entry<String, Integer> d : docFreq.entrySet()) {
            idf.put(d.getKey(), Math.log((n + 1.0) / (d.getValue() + 1.0)) + 1.0);
        }
    }

    private Map<String, Double> vectorize(List<String> tokens) {
        Map<String, Double> vector = new HashMap<>();
        for (String t : tokens) vector.merge(t, 1.0, Double::sum);
        double defaultIdf = Math.log(entries.size() + 1.0) + 1.0;
        for (Map.Entry<String, Double> e : vector.entrySet()) {
            double tf = e.getValue() / tokens.size();
            e.setValue(tf * idf.getOrDefault(e.getKey(), defaultIdf));
        }
        return vector;
    }

    /**
     * Final match score = average of cosine similarity (overall shape match) and query coverage
     * (how much of the question's important words appear in the FAQ). Coverage keeps short
     * questions from being penalised by long FAQ entries.
     */
    private double score(List<String> queryTokens, Map<String, Double> queryVector, FaqEntry entry) {
        double cos = cosine(queryVector, vectors.get(entry));
        double defaultIdf = Math.log(entries.size() + 1.0) + 1.0;
        java.util.Set<String> docTerms = new java.util.HashSet<>(entry.getTokens());
        double matched = 0, total = 0;
        for (String t : new java.util.HashSet<>(queryTokens)) {
            double w = idf.getOrDefault(t, defaultIdf);
            total += w;
            if (docTerms.contains(t)) matched += w;
        }
        double coverage = total == 0 ? 0 : matched / total;
        return 0.5 * cos + 0.5 * coverage;
    }

    private double cosine(Map<String, Double> a, Map<String, Double> b) {
        double dot = 0, normA = 0, normB = 0;
        for (Map.Entry<String, Double> e : a.entrySet()) {
            normA += e.getValue() * e.getValue();
            Double other = b.get(e.getKey());
            if (other != null) dot += e.getValue() * other;
        }
        for (double v : b.values()) normB += v * v;
        if (normA == 0 || normB == 0) return 0;
        return dot / (Math.sqrt(normA) * Math.sqrt(normB));
    }
}
