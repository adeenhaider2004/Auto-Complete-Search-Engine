package engine;

import java.util.List;

/**
 * SearchEngine — Central Controller
 *
 * Integrates all 5 data structures:
 *   1. SearchHistory  (LinkedList) — stores past queries
 *   2. SearchStack    (Stack)      — enables undo
 *   3. SearchQueue    (Queue)      — queues queries for processing
 *   4. AutoCompleteTrie (Trie/Tree)— real-time auto-complete
 *   5. WordDictionaryBST (BST)    — sorted word dictionary & validation
 */
public class SearchEngine {

    private final SearchHistory     history;
    private final SearchStack       undoStack;
    private final SearchQueue       searchQueue;
    private final AutoCompleteTrie  trie;
    private final WordDictionaryBST dictionary;

    private String lastResult;

    public SearchEngine() {
        history      = new SearchHistory();
        undoStack    = new SearchStack();
        searchQueue  = new SearchQueue();
        trie         = new AutoCompleteTrie();
        dictionary   = new WordDictionaryBST();
        lastResult   = null;

        loadDefaultDictionary();
    }

    /**
     * Pre-load a set of common words so auto-complete works out of the box.
     * These are inserted into BOTH the Trie (for prefix suggestions)
     * and the BST (for dictionary lookup).
     */
    private void loadDefaultDictionary() {
        String[] words = {
            "algorithm", "array", "binary", "boolean", "branch",
            "cache", "class", "code", "compile", "compiler",
            "data", "debug", "delete", "depth", "design",
            "exception", "execute", "expression",
            "file", "float", "for", "function",
            "graph", "generic",
            "hash", "heap", "height",
            "index", "inheritance", "insert", "integer", "interface",
            "java", "json",
            "key", "keyword",
            "lambda", "linked", "list", "logic", "loop",
            "map", "merge", "method", "model",
            "network", "node", "null",
            "object", "operator", "overflow",
            "package", "parameter", "parse", "pointer", "print",
            "query", "queue",
            "recursion", "reference", "return", "runtime",
            "search", "sort", "stack", "string", "syntax",
            "tree", "trie", "type",
            "variable", "void",
            "while", "word",
            "xml",
            "zero"
        };

        for (String word : words) {
            trie.insert(word);
            dictionary.insert(word);
        }

        System.out.println("[SearchEngine] Dictionary loaded: " + dictionary.size() + " words.");
    }

    // ── Core Search ──────────────────────────────────────────────────

    /**
     * Process a user search query.
     * Steps:
     *   1. Enqueue the query
     *   2. Dequeue and process it
     *   3. Add to history (LinkedList)
     *   4. Push to undo stack (Stack)
     *   5. Increment frequency in trie
     *   6. Auto-insert into dictionary & trie if new
     */
    public String search(String query) {
        if (query == null || query.isBlank()) return "Please enter a search query.";

        query = query.toLowerCase().trim();

        // Step 1 & 2: Queue the search
        searchQueue.enqueue(query);
        String processedQuery = searchQueue.dequeue();

        // Step 3: Add to history
        history.addSearch(processedQuery);

        // Step 4: Push to undo stack
        undoStack.push(processedQuery);

        // Step 5: Increment frequency in trie
        if (trie.search(processedQuery)) {
            trie.incrementFrequency(processedQuery);
        } else {
            // Step 6: New word — add to both structures
            trie.insert(processedQuery);
            dictionary.insert(processedQuery);
        }

        boolean inDict = dictionary.search(processedQuery);
        lastResult = processedQuery;

        return String.format("Search complete: \"%s\" | In dictionary: %s | History size: %d",
                processedQuery, inDict, history.size());
    }

    // ── Auto-Complete ─────────────────────────────────────────────────

    /**
     * Get auto-complete suggestions from the Trie.
     * @param prefix user's partial input
     * @return list of suggested words (up to 10)
     */
    public List<String> getSuggestions(String prefix) {
        return trie.getSuggestions(prefix);
    }

    // ── Undo ──────────────────────────────────────────────────────────

    /**
     * Undo the last search using the Stack.
     * Removes from both stack and history.
     */
    public String undoLastSearch() {
        String undone = undoStack.pop();
        if (undone == null) return "Nothing to undo.";
        history.removeLatest();
        return "Undone: \"" + undone + "\"";
    }

    // ── Dictionary Management ─────────────────────────────────────────

    /** Add a custom word to the dictionary and trie. */
    public void addWord(String word) {
        trie.insert(word);
        dictionary.insert(word);
    }

    /** Remove a word from the dictionary and trie. */
    public boolean removeWord(String word) {
        boolean fromDict = dictionary.delete(word);
        boolean fromTrie = trie.delete(word);
        return fromDict || fromTrie;
    }

    /** Get all dictionary words in alphabetical order (BST in-order). */
    public List<String> getDictionaryInOrder() {
        return dictionary.inOrder();
    }

    /** Range search in BST. */
    public List<String> rangeSearch(String lo, String hi) {
        return dictionary.rangeSearch(lo, hi);
    }

    // ── History & Queue ───────────────────────────────────────────────

    public List<String> getSearchHistory()  { return history.getAllSearches(); }
    public boolean      isHistoryEmpty()    { return history.isEmpty(); }
    public int          getHistorySize()    { return history.size(); }
    public void         clearHistory()      { history.clear(); undoStack.clear(); }

    public String  getLastResult()  { return lastResult; }

    // ── Stats ─────────────────────────────────────────────────────────

    public void printStats() {
        System.out.println("=== Search Engine Stats ===");
        System.out.println("Dictionary words (BST): " + dictionary.size());
        System.out.println("BST height:             " + dictionary.height());
        System.out.println("Trie word count:        " + trie.getWordCount());
        System.out.println("Search history:         " + history.size());
        System.out.println("Undo stack depth:       " + undoStack.size());
        System.out.println("===========================");
    }

    // Expose sub-components (for demo/testing)
    public AutoCompleteTrie  getTrie()       { return trie; }
    public WordDictionaryBST getDictionary() { return dictionary; }
    public SearchHistory     getHistory()    { return history; }
    public SearchStack       getUndoStack()  { return undoStack; }
    public SearchQueue       getSearchQueue(){ return searchQueue; }
}
