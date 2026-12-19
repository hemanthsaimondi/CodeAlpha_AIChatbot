# CodeAlpha_AIChatbot

Java chatbot with NLP and a GUI (CodeAlpha Java Programming Internship, Task 3).
It answers frequently asked questions about the CodeAlpha Java internship and a few Java basics.

## How it works
1. **Rule-based intents** handle greetings, thanks, goodbye and `help`.
2. **NLP pipeline** (`TextProcessor`): lowercase, remove punctuation, tokenize, remove stop words, light stemming.
3. **Retrieval model** (`ChatBot`): each FAQ and the user question become TF-IDF vectors. The FAQ with the
   highest **cosine similarity** is returned. A mid-level score gives a "Did you mean...?" suggestion, and a
   low score gives a polite fallback.
4. **Interface**: Swing GUI (real-time chat window) or a console mode.

## Files
| File | Purpose |
|------|---------|
| `TextProcessor.java` | Tokenizing, stop-word removal, stemming |
| `FaqEntry.java` | One question/answer with its tokens |
| `KnowledgeBase.java` | The FAQ data (easy to extend) |
| `ChatBot.java` | Intents + TF-IDF / cosine similarity matching |
| `ChatbotGUI.java` | Swing chat window |
| `ChatbotApp.java` | Main entry point |

## Run
```
javac *.java
java ChatbotApp            # GUI
java ChatbotApp console    # text mode
```
Requires Java 8+.

## Extend it
Add new `kb.add(new FaqEntry(question, keywords, answer));` lines in `KnowledgeBase.java`.
