import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/** Basic NLP pipeline: lowercase, tokenize, remove stop words, stem. */
public class TextProcessor {
    private static final Set<String> STOP_WORDS = new HashSet<>(Arrays.asList(
            "a", "an", "the", "is", "are", "was", "were", "be", "to", "of", "in", "on", "at", "for",
            "and", "or", "do", "does", "did", "i", "me", "my", "you", "your", "it", "this", "that",
            "can", "could", "would", "should", "what", "how", "please", "tell", "about", "with",
            "there", "any", "have", "has", "get", "if", "so", "will", "am", "need", "want",
            "which", "explain", "describe", "define", "work", "works", "tell", "give", "show"));

    /** Converts raw text into a list of meaningful, stemmed tokens. */
    public static List<String> process(String text) {
        List<String> tokens = new ArrayList<>();
        String cleaned = text.toLowerCase().replaceAll("[^a-z0-9 ]", " ");
        for (String word : cleaned.split("\\s+")) {
            if (word.isEmpty() || STOP_WORDS.contains(word)) continue;
            tokens.add(stem(word));
        }
        return tokens;
    }

    /** A very light suffix-stripping stemmer (e.g. "submitting" -> "submit"). */
    static String stem(String w) {
        if (w.length() > 5 && w.endsWith("ing")) {
            w = undouble(w.substring(0, w.length() - 3));
        } else if (w.length() > 4 && w.endsWith("ies")) {
            w = w.substring(0, w.length() - 3) + "y";
        } else if (w.length() > 4 && w.endsWith("ed")) {
            w = undouble(w.substring(0, w.length() - 2));
        } else if (w.length() > 3 && w.endsWith("s") && !w.endsWith("ss")) {
            w = w.substring(0, w.length() - 1);
        }
        return w;
    }

    private static String undouble(String w) {
        int n = w.length();
        if (n > 2 && w.charAt(n - 1) == w.charAt(n - 2) && "lsz".indexOf(w.charAt(n - 1)) < 0) {
            return w.substring(0, n - 1);
        }
        return w;
    }
}
