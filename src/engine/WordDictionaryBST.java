package engine;

import java.util.ArrayList;
import java.util.List;

/**
 * BSTNode — Node for Binary Search Tree.
 */
class BSTNode {
    String word;
    BSTNode left, right;

    public BSTNode(String word) {
        this.word  = word;
        this.left  = null;
        this.right = null;
    }
}

/**
 * WordDictionaryBST — Binary Search Tree
 * Stores the dictionary of known/valid words in sorted order.
 * Used for fast lookup and sorted retrieval of the word bank.
 *
 * Operations:
 *  - insert(word)              → inserts a word (no duplicates)
 *  - search(word)              → O(log n) exact lookup
 *  - delete(word)              → removes a word
 *  - inOrder()                 → alphabetically sorted word list
 *  - rangeSearch(lo, hi)       → words between two letters
 *  - getWordsWithPrefix(pfx)   → prefix-based retrieval from BST
 */
public class WordDictionaryBST {

    private BSTNode root;
    private int size;

    public WordDictionaryBST() {
        root = null;
        size = 0;
    }

    // ── Insert ───────────────────────────────────────────────────────

    public void insert(String word) {
        if (word == null || word.isBlank()) return;
        word = word.toLowerCase().trim();
        if (!search(word)) {
            root = insertRec(root, word);
            size++;
        }
    }

    private BSTNode insertRec(BSTNode node, String word) {
        if (node == null) return new BSTNode(word);
        int cmp = word.compareTo(node.word);
        if      (cmp < 0) node.left  = insertRec(node.left,  word);
        else if (cmp > 0) node.right = insertRec(node.right, word);
        return node;
    }

    // ── Search ───────────────────────────────────────────────────────

    public boolean search(String word) {
        if (word == null) return false;
        return searchRec(root, word.toLowerCase().trim());
    }

    private boolean searchRec(BSTNode node, String word) {
        if (node == null) return false;
        int cmp = word.compareTo(node.word);
        if      (cmp == 0) return true;
        else if (cmp <  0) return searchRec(node.left,  word);
        else               return searchRec(node.right, word);
    }

    // ── Delete ───────────────────────────────────────────────────────

    public boolean delete(String word) {
        if (!search(word)) return false;
        root = deleteRec(root, word.toLowerCase().trim());
        size--;
        return true;
    }

    private BSTNode deleteRec(BSTNode node, String word) {
        if (node == null) return null;
        int cmp = word.compareTo(node.word);
        if (cmp < 0) {
            node.left  = deleteRec(node.left,  word);
        } else if (cmp > 0) {
            node.right = deleteRec(node.right, word);
        } else {
            // Node to delete found
            if (node.left  == null) return node.right;
            if (node.right == null) return node.left;
            // Two children: replace with in-order successor
            BSTNode successor = findMin(node.right);
            node.word  = successor.word;
            node.right = deleteRec(node.right, successor.word);
        }
        return node;
    }

    private BSTNode findMin(BSTNode node) {
        while (node.left != null) node = node.left;
        return node;
    }

    // ── Traversals ───────────────────────────────────────────────────

    /** Returns all words in alphabetical order (In-Order traversal). */
    public List<String> inOrder() {
        List<String> result = new ArrayList<>();
        inOrderRec(root, result);
        return result;
    }

    private void inOrderRec(BSTNode node, List<String> result) {
        if (node == null) return;
        inOrderRec(node.left,  result);
        result.add(node.word);
        inOrderRec(node.right, result);
    }

    /** Returns words that start with the given prefix (via BST traversal). */
    public List<String> getWordsWithPrefix(String prefix) {
        List<String> result = new ArrayList<>();
        if (prefix == null || prefix.isBlank()) return result;
        prefix = prefix.toLowerCase().trim();
        collectWithPrefix(root, prefix, result);
        return result;
    }

    private void collectWithPrefix(BSTNode node, String prefix, List<String> result) {
        if (node == null) return;
        if (node.word.startsWith(prefix)) {
            result.add(node.word);
            collectWithPrefix(node.left,  prefix, result);
            collectWithPrefix(node.right, prefix, result);
        } else {
            int cmp = prefix.compareTo(node.word);
            if (cmp < 0) collectWithPrefix(node.left,  prefix, result);
            else         collectWithPrefix(node.right, prefix, result);
        }
    }

    /** Returns words alphabetically between lo and hi (inclusive). */
    public List<String> rangeSearch(String lo, String hi) {
        List<String> result = new ArrayList<>();
        rangeRec(root, lo.toLowerCase(), hi.toLowerCase(), result);
        return result;
    }

    private void rangeRec(BSTNode node, String lo, String hi, List<String> result) {
        if (node == null) return;
        if (node.word.compareTo(lo) > 0) rangeRec(node.left, lo, hi, result);
        if (node.word.compareTo(lo) >= 0 && node.word.compareTo(hi) <= 0) result.add(node.word);
        if (node.word.compareTo(hi) < 0) rangeRec(node.right, lo, hi, result);
    }

    /** Height of the BST. */
    public int height() { return heightRec(root); }

    private int heightRec(BSTNode node) {
        if (node == null) return 0;
        return 1 + Math.max(heightRec(node.left), heightRec(node.right));
    }

    public int size()    { return size; }
    public boolean isEmpty() { return root == null; }
}
