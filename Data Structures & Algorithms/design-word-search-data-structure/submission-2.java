class TrieNode {
    public Map<Character, TrieNode> children;
    public boolean word;

    public TrieNode() {
        children = new HashMap<>();
        word = false;
    }
}

class WordDictionary {
    TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode cur = root;
        char[] wordChars = word.toCharArray();
        for (char c: wordChars) {
            if (!cur.children.containsKey(c)) {
                cur.children.put(c, new TrieNode());
            }
            cur = cur.children.get(c);
        }
        cur.word = true;
    }

    public boolean search(String word) {
        return dfs(0, word, this.root);
    }

    private boolean dfs(int startIndex, String word, TrieNode root){
        TrieNode cur = root;
        char[] wordChars = word.toCharArray();
        for (int i = startIndex; i < word.length(); i++) {
            char c = wordChars[i];

            // Case: current char is "."
            if (c == '.') {
                for (TrieNode child: cur.children.values()) {
                    if (dfs(i + 1, word, child)) return true;
                }
                return false;
            }

            // Case: current char is any other letter.
            if (!cur.children.containsKey(c)) return false;
            cur = cur.children.get(c);
        }
        return cur.word;
    }
}
