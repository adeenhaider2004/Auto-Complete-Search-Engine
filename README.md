# 🔍 Auto-Complete Search Engine

A **Java-based Auto-Complete Search Engine** built as a DSA (Data Structures and Algorithms) project. This project demonstrates the practical integration of **5 core data structures** working together to simulate a real-world search engine.

---

## 📌 Data Structures Used

| Data Structure | Class | Role in Project |
|---|---|---|
| **LinkedList** | `SearchHistory` | Stores past search queries (most recent first) |
| **Stack** | `SearchStack` | Enables "Undo Last Search" (LIFO) |
| **Queue** | `SearchQueue` | Queues search requests for processing (FIFO) |
| **Trie (Tree)** | `AutoCompleteTrie` | Powers real-time auto-complete suggestions |
| **BST** | `WordDictionaryBST` | Stores the sorted word dictionary for fast lookup |

---

## 🏗️ Project Structure

```
Auto-Complete-Search-Engine/
│
├── src/
│   ├── Main.java                    ← Entry point (Demo + Interactive CLI)
│   └── engine/
│       ├── Node.java                ← Generic node (used by LinkedList & Stack)
│       ├── SearchHistory.java       ← Singly LinkedList — search history
│       ├── SearchStack.java         ← Stack (LIFO) — undo functionality
│       ├── SearchQueue.java         ← Queue (FIFO) — search request queue
│       ├── AutoCompleteTrie.java    ← Trie (26-ary Tree) — auto-complete
│       ├── WordDictionaryBST.java   ← BST — sorted dictionary & validation
│       └── SearchEngine.java        ← Central controller — integrates all DSes
│
└── README.md
```

---

## ⚙️ How It Works

### 1. LinkedList → `SearchHistory`
Every search query is stored as a node in a singly linked list. New queries are added at the **head** (O(1) insertion), keeping the most recent search at the front.

### 2. Stack → `SearchStack`
Every search is **pushed** onto the stack. When the user hits **Undo**, the top element is **popped** — reverting to the previous search state. Built on top of a linked node chain.

### 3. Queue → `SearchQueue`
Simulates a real search engine's query pipeline. Queries are **enqueued** at the rear and **dequeued** from the front (FIFO order), mimicking how a backend server processes requests sequentially.

### 4. Trie (Tree) → `AutoCompleteTrie`
The heart of the auto-complete feature. Words are inserted character-by-character into a 26-ary tree. Given any prefix (e.g., `"so"`), the Trie traverses to that prefix node and performs a **DFS** to collect all matching words — returned ranked by **search frequency**.

### 5. BST → `WordDictionaryBST`
The dictionary of valid words is stored in a Binary Search Tree. Supports:
- **O(log n)** exact-match search
- **In-order traversal** → alphabetical word list
- **Range search** → all words between two alphabetical bounds
- **Prefix-based retrieval** from the BST

---

## 🚀 How to Run

### Prerequisites
- Java 17+ (JDK)

### Compile
```bash
mkdir out
javac -d out src/engine/*.java src/Main.java
```

### Run
```bash
java -cp out Main
```

---

## 🖥️ CLI Commands (Interactive Mode)

| Command | Description |
|---|---|
| `search <query>` | Search for a term (uses Queue → LinkedList → Stack → Trie → BST) |
| `suggest <prefix>` | Get auto-complete suggestions from the Trie |
| `undo` | Undo the last search (Stack pop) |
| `history` | Show all search history (LinkedList traversal) |
| `dict` | Display full dictionary in alphabetical order (BST in-order) |
| `add <word>` | Add a word to the dictionary and Trie |
| `remove <word>` | Remove a word from the dictionary and Trie |
| `range <lo> <hi>` | BST range search between two words |
| `stats` | Show engine statistics |
| `clear` | Clear search history |
| `exit` | Quit |

---

## 💡 Sample Output

```
[1] TRIE — Auto-Complete Suggestions
  Prefix "so" → [sort]
  Prefix "li" → [linked, list]
  Prefix "tr" → [tree, trie]

[2] QUEUE + LINKEDLIST + STACK — Processing Searches
  Search complete: "stack" | In dictionary: true | History size: 1
  Search complete: "queue" | In dictionary: true | History size: 2

[3] STACK — Undo Last Search
  Undone: "sort"
  History after undo: [tree, linked, queue, stack]

[4] BST — Range Search ['ha' → 'hz']
  [hash, hashmap, heap, heapsort, height, huffman]
```

---

## 👨‍💻 Author

**Adeen Haider**  
DSA Project — Java  
GitHub: [@adeenhaider2004](https://github.com/adeenhaider2004)
