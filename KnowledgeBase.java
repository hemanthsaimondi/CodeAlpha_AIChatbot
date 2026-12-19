import java.util.ArrayList;
import java.util.List;

/** Built-in FAQs: the CodeAlpha internship plus a few Java basics. */
public class KnowledgeBase {

    public static List<FaqEntry> load() {
        List<FaqEntry> kb = new ArrayList<>();

        kb.add(new FaqEntry("What is the CodeAlpha Java internship?",
                "overview program programme about details online virtual remote",
                "It is a virtual, fully online Java Programming internship at CodeAlpha. You work on practical "
                + "assignments and projects covering Java fundamentals, OOP, data structures, multithreading and "
                + "file handling. The program overview also mentions frameworks like Spring and Hibernate. "
                + "For this batch it runs from 10 December 2026 to 10 January 2027."));

        kb.add(new FaqEntry("How long is the internship and when does it end?",
                "duration dates start end deadline time frame months weeks period",
                "This batch runs from 10 December 2026 to 10 January 2027. Complete your assigned projects "
                + "within the mentioned time frame."));

        kb.add(new FaqEntry("What are the Java tasks I can choose from?",
                "task list projects assignments options available choose",
                "There are 4 tasks: (1) Student Grade Tracker, (2) Stock Trading Platform, "
                + "(3) Artificial Intelligence Chatbot, (4) Hotel Reservation System. "
                + "You must complete any 2 or 3 of them."));

        kb.add(new FaqEntry("How many tasks must I complete to get the certificate?",
                "minimum certificate eligible eligibility completion criteria incomplete required number",
                "To be eligible for the certificate you must complete a minimum of two or three tasks. "
                + "Submitting only one task is considered incomplete and no certificate is issued."));

        kb.add(new FaqEntry("What perks do interns get?",
                "benefits perks certificate recommendation letter placement job resume offer unique id qr",
                "Interns receive: an internship offer letter, a completion certificate (QR verified), a unique ID "
                + "certificate, a letter of recommendation (based on performance), job opportunities / placement "
                + "support, and resume building support."));

        kb.add(new FaqEntry("How do I submit my completed task?",
                "submission submit form whatsapp group upload steps instructions",
                "Submit only through the submission form that is shared in your WhatsApp group. Before that: "
                + "upload your full source code to GitHub, post a video explanation on LinkedIn with the repo link, "
                + "and then fill in the form following its instructions carefully."));

        kb.add(new FaqEntry("What should my GitHub repository be named?",
                "github repo repository name naming source code upload git",
                "Name it CodeAlpha_ProjectName, for example CodeAlpha_StudentGradeTracker. "
                + "Upload your complete source code to it."));

        kb.add(new FaqEntry("What do I need to post on LinkedIn?",
                "linkedin video post tag explanation share status social media",
                "Two things: (1) share your internship status on LinkedIn tagging @CodeAlpha, and "
                + "(2) post a video explanation of your project along with the GitHub repo link."));

        kb.add(new FaqEntry("Will I get a stipend?",
                "stipend pay payment salary money paid get paid earn stipends income",
                "A performance-based stipend may be provided, depending on your performance, participation, "
                + "contribution and completion of assigned work, as per the applicable terms of the program. "
                + "It is not guaranteed."));

        kb.add(new FaqEntry("How can I contact CodeAlpha?",
                "contact email phone whatsapp website support help reach number address",
                "Website: www.codealpha.tech | WhatsApp: +91 9336576683 | "
                + "Email: services@codealpha.tech or services.codealpha@gmail.com"));

        kb.add(new FaqEntry("What is Task 1, the Student Grade Tracker?",
                "task 1 one student grade tracker average highest lowest scores marks",
                "Build a Java program to input and manage student grades: calculate average, highest and lowest "
                + "scores, store data in arrays or ArrayLists, and display a summary report. "
                + "The interface can be console-based or GUI-based."));

        kb.add(new FaqEntry("What is Task 2, the Stock Trading Platform?",
                "task 2 two stock trading platform market buy sell portfolio shares",
                "Simulate a basic stock trading environment with market data display, buy/sell operations and "
                + "portfolio performance tracking over time. Use OOP for stocks, users and transactions. "
                + "File I/O or a database for saving the portfolio is optional."));

        kb.add(new FaqEntry("What is Task 3, the AI Chatbot?",
                "task 3 three artificial intelligence chatbot bot nlp natural language machine learning faq",
                "Create a Java chatbot for interactive communication using NLP techniques, with machine learning "
                + "or rule-based answers, trained on frequently asked questions, and integrated with a GUI or web "
                + "interface for real-time interaction. (That is exactly what this bot is!)"));

        kb.add(new FaqEntry("What is Task 4, the Hotel Reservation System?",
                "task 4 four hotel reservation booking rooms payment cancel database",
                "Design a system to search, book and manage hotel rooms with categories like Standard, Deluxe and "
                + "Suite. Users can make and cancel reservations, simulate payment and view booking details. "
                + "Use OOP plus a database or file I/O to store bookings and availability."));

        kb.add(new FaqEntry("What is the difference between JDK, JRE and JVM?",
                "java jdk jre jvm virtual machine runtime development kit compiler javac install",
                "JVM runs Java bytecode. JRE = JVM + libraries needed to run programs. JDK = JRE + development "
                + "tools like javac (the compiler). You need the JDK to compile and run your own code."));

        kb.add(new FaqEntry("What are the four pillars of OOP?",
                "oop object oriented encapsulation inheritance polymorphism abstraction principles pillars",
                "Encapsulation (hide data behind methods), Inheritance (reuse a parent class), Polymorphism "
                + "(one interface, many forms) and Abstraction (expose only what matters)."));

        kb.add(new FaqEntry("What is the difference between an array and an ArrayList?",
                "array arraylist list collection size dynamic resize fixed",
                "An array has a fixed size and can hold primitives. An ArrayList grows and shrinks dynamically, "
                + "holds objects only, and provides handy methods like add, remove and contains."));

        kb.add(new FaqEntry("What is an exception and how do I handle it in Java?",
                "exception error try catch finally throw throws handling runtime",
                "An exception is an event that disrupts normal flow. Handle it with try { ... } catch "
                + "(ExceptionType e) { ... } and optionally finally { ... } for cleanup code."));

        kb.add(new FaqEntry("What is multithreading in Java?",
                "multithreading thread threads concurrent parallel runnable executor synchronized",
                "Multithreading runs several threads of execution at the same time within one program. "
                + "Create threads with the Thread class or Runnable, or use an ExecutorService, and use "
                + "synchronized blocks to avoid race conditions."));

        kb.add(new FaqEntry("What is the difference between an interface and an abstract class?",
                "interface abstract class implements extends difference",
                "An interface defines a contract (a class can implement many). An abstract class can hold state "
                + "and partial implementation, but a class can extend only one."));

        return kb;
    }
}
