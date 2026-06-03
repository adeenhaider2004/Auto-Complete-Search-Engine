package engine;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * TrieNode — Node for the Trie (Tree) data structure.
 * Each node represents one character.
 */
class TrieNode {
    Map<Character, TrieNode> children;
    boolean isEndOfWord;
    int frequency; // how often this word was searched

    public TrieNode() {
        children    = new HashMap<>();
        isEndOfWord = false;
        frequency   = 0;
    }
}

/**
 * AutoCompleteTrie — Trie (26-ary Tree)
 * Powers the real-time auto-complete feature.
 *
 * Operations:
 *  - insert(word)              → adds a word to the trie
 *  - search(word)              → exact match check
 *  - startsWith(prefix)        → prefix check
 *  - getSuggestions(prefix)    → returns all words with given prefix
 *  - incrementFrequency(word)  → tracks search count for ranking
 */
public class AutoCompleteTrie {

    private final TrieNode root;
    private int wordCount;

    public AutoCompleteTrie() {
        root      = new TrieNode();
        wordCount = 0;
    }

    /** Insert a word into the trie. */
    public void insert(String word) {
        if (word == null || word.isBlank()) return;
        word = word.toLowerCase().trim();
        TrieNode current = root;
        for (char ch : word.toCharArray()) {
            current.children.putIfAbsent(ch, new TrieNode());
            current = current.children.get(ch);
        }
        if (!current.isEndOfWord) wordCount++;
        current.isEndOfWord = true;
    }

    /** Return true if the exact word exists in the trie. */
    public boolean search(String word) {
        TrieNode node = getNode(word);
        return node != null && node.isEndOfWord;
    }

    /** Return true if any word starts with the given prefix. */
    public boolean startsWith(String prefix) {
        return getNode(prefix) != null;
    }

    /** Increment the frequency of a word (called when user searches it). */
    public void incrementFrequency(String word) {
        word = word.toLowerCase().trim();
        TrieNode node = getNode(word);
        if (node != null && node.isEndOfWord) {
            node.frequency++;
        }
    }

    /**
     * Return all words in the trie that begin with the given prefix.
     * Results are sorted by frequency (most searched first).
     * Limit: top 10 suggestions.
     */
    public List<String> getSuggestions(String prefix) {
        List<String> suggestions = new ArrayList<>();
        if (prefix == null || prefix.isBlank()) return suggestions;

        prefix = prefix.toLowerCase().trim();
        TrieNode startNode = getNode(prefix);
        if (startNode == null) return suggestions;

        // DFS from the prefix node
        collectWords(startNode, new StringBuilder(prefix), suggestions);

        // Sort by frequency descending, then alphabetically
        suggestions.sort((a, b) -> {
            int freqA = getFrequency(a);
            int freqB = getFrequency(b);
            if (freqB != freqA) return Integer.compare(freqB, freqA);
            return a.compareTo(b);
        });

        // Return top 10
        return suggestions.subList(0, Math.min(10, suggestions.size()));
    }

    /** Helper: get frequency of a word. */
    public int getFrequency(String word) {
        TrieNode node = getNode(word.toLowerCase().trim());
        return (node != null && node.isEndOfWord) ? node.frequency : 0;
    }

    /** Delete a word from the trie. */
    public boolean delete(String word) {
        if (!search(word)) return false;
        deleteHelper(root, word.toLowerCase().trim(), 0);
        wordCount--;
        return true;
    }

    // ── Private Helpers ──────────────────────────────────────────────

    private TrieNode getNode(String prefix) {
        if (prefix == null) return null;
        TrieNode current = root;
        for (char ch : prefix.toLowerCase().toCharArray()) {
            if (!current.children.containsKey(ch)) return null;
            current = current.children.get(ch);
        }
        return current;
    }

    private void collectWords(TrieNode node, StringBuilder current, List<String> result) {
        if (node.isEndOfWord) result.add(current.toString());
        for (Map.Entry<Character, TrieNode> entry : node.children.entrySet()) {
            current.append(entry.getKey());
            collectWords(entry.getValue(), current, result);
            current.deleteCharAt(current.length() - 1);
        }
    }

    private boolean deleteHelper(TrieNode current, String word, int index) {
        if (index == word.length()) {
            if (!current.isEndOfWord) return false;
            current.isEndOfWord = false;
            return current.children.isEmpty();
        }
        char ch = word.charAt(index);
        TrieNode node = current.children.get(ch);
        if (node == null) return false;
        boolean shouldDelete = deleteHelper(node, word, index + 1);
        if (shouldDelete) current.children.remove(ch);
        return shouldDelete && !current.isEndOfWord && current.children.isEmpty();
    }

    public int getWordCount() { return wordCount; }
}
