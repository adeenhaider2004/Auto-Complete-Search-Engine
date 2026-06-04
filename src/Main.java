import engine.SearchEngine;

import java.util.List;
import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════════════════════╗
 *  Auto-Complete Search Engine — Main Entry Point
 *  Data Structures Used:
 *    • LinkedList  → Search History
 *    • Stack       → Undo Last Search
 *    • Queue       → Search Request Queue
 *    • Trie (Tree) → Auto-Complete Suggestions
 *    • BST         → Sorted Word Dictionary
 * ╚══════════════════════════════════════════════════════════╝
 */
public class Main {

    private static final SearchEngine engine = new SearchEngine();

    public static void main(String[] args) {

        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════╗");
        System.out.println("║         AUTO-COMPLETE SEARCH ENGINE (DSA Project)        ║");
        System.out.println("║  LinkedList | Stack | Queue | Trie (Tree) | BST          ║");
        System.out.println("╚══════════════════════════════════════════════════════════╝");
        System.out.println();

        // Run demo first, then open interactive mode
        runDemo();
        runInteractive();
    }

    // ── Demo Mode ─────────────────────────────────────────────────────

    private static void runDemo() {
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│              DEMO MODE                  │");
        System.out.println("└─────────────────────────────────────────┘");

        // === Trie: Auto-Complete Suggestions ===
        System.out.println("\n[1] TRIE — Auto-Complete Suggestions");
        String[] prefixes = {"so", "li", "al", "he", "tr"};
        for (String p : prefixes) {
            List<String> suggestions = engine.getSuggestions(p);
            System.out.printf("  Prefix \"%s\" → %s%n", p, suggestions);
        }

        // === Queue + LinkedList + Stack: Searches ===
        System.out.println("\n[2] QUEUE + LINKEDLIST + STACK — Processing Searches");
        String[] queries = {"stack", "queue", "linked", "tree", "algorithm", "sort"};
        for (String q : queries) {
            System.out.println("  " + engine.search(q));
        }

        // === Stack: Undo ===
        System.out.println("\n[3] STACK — Undo Last Search");
        System.out.println("  " + engine.undoLastSearch());
        System.out.println("  " + engine.undoLastSearch());
        System.out.println("  History after undo: " + engine.getSearchHistory());

        // === BST: Dictionary Operations ===
        System.out.println("\n[4] BST — Dictionary Operations");
        engine.addWord("hashmap");
        engine.addWord("heapsort");
        engine.addWord("huffman");
        List<String> hWords = engine.rangeSearch("ha", "hz");
        System.out.println("  Words in BST between 'ha' and 'hz': " + hWords);
        System.out.println("  BST In-Order (first 10): " + engine.getDictionaryInOrder().subList(0, 10));

        // === Stats ===
        System.out.println();
        engine.printStats();

        System.out.println("\n─────────────────────────────────────────────────────────");
    }

    // ── Interactive Mode ──────────────────────────────────────────────

    private static void runInteractive() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n┌─────────────────────────────────────────┐");
        System.out.println("│           INTERACTIVE MODE              │");
        System.out.println("│  Commands:                              │");
        System.out.println("│  search <query>  → search for a term   │");
        System.out.println("│  suggest <pfx>   → get suggestions     │");
        System.out.println("│  undo            → undo last search     │");
        System.out.println("│  history         → show search history  │");
        System.out.println("│  dict            → show dictionary      │");
        System.out.println("│  add <word>      → add word to dict     │");
        System.out.println("│  remove <word>   → remove from dict     │");
        System.out.println("│  range <lo> <hi> → BST range search    │");
        System.out.println("│  stats           → show engine stats    │");
        System.out.println("│  clear           → clear history        │");
        System.out.println("│  exit            → quit                 │");
        System.out.println("└─────────────────────────────────────────┘");

        while (true) {
            System.out.print("\n> ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) continue;

            String[] parts = input.split("\\s+", 3);
            String cmd = parts[0].toLowerCase();

            switch (cmd) {
                case "search" -> {
                    if (parts.length < 2) { System.out.println("Usage: search <query>"); break; }
                    System.out.println(engine.search(parts[1]));
                }
                case "suggest" -> {
                    if (parts.length < 2) { System.out.println("Usage: suggest <prefix>"); break; }
                    List<String> sug = engine.getSuggestions(parts[1]);
                    System.out.println("Suggestions for \"" + parts[1] + "\": " + (sug.isEmpty() ? "None found." : sug));
                }
                case "undo" -> System.out.println(engine.undoLastSearch());
                case "history" -> {
                    List<String> h = engine.getSearchHistory();
                    if (h.isEmpty()) System.out.println("No search history.");
                    else { System.out.println("Search History (most recent first):"); h.forEach(s -> System.out.println("  - " + s)); }
                }
                case "dict" -> {
                    List<String> dict = engine.getDictionaryInOrder();
                    System.out.println("Dictionary (" + dict.size() + " words, alphabetical):");
                    dict.forEach(w -> System.out.print(w + "  "));
                    System.out.println();
                }
                case "add" -> {
                    if (parts.length < 2) { System.out.println("Usage: add <word>"); break; }
                    engine.addWord(parts[1]);
                    System.out.println("Added: \"" + parts[1] + "\"");
                }
                case "remove" -> {
                    if (parts.length < 2) { System.out.println("Usage: remove <word>"); break; }
                    boolean removed = engine.removeWord(parts[1]);
                    System.out.println(removed ? "Removed: \"" + parts[1] + "\"" : "Word not found.");
                }
                case "range" -> {
                    if (parts.length < 3) { System.out.println("Usage: range <lo> <hi>"); break; }
                    System.out.println("Range [" + parts[1] + " - " + parts[2] + "]: " + engine.rangeSearch(parts[1], parts[2]));
                }
                case "stats" -> engine.printStats();
                case "clear" -> { engine.clearHistory(); System.out.println("History cleared."); }
                case "exit", "quit" -> { System.out.println("Goodbye!"); sc.close(); return; }
                default -> System.out.println("Unknown command. Type a valid command or 'exit'.");
            }
        }
    }
}
