
class Solution {
    public String longestCommonPrefix(String[] strs) {
        Trie trie = new Trie();
        for(String word: strs) {
            trie.insert(word);
        }
        return trie.checkForLongestCommonPrefix();
    }
}

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEndOfWord = false;
    int childCount = 0;
}

class Trie {
    private TrieNode root; 
    public Trie() {
        root = new TrieNode();
    }

    public void insert(String word) {
        char[] characterList = word.toCharArray();
        TrieNode node = root;
        for(char character : characterList) {
            int characterIndex = character - 'a';
            if(node.children[characterIndex] == null) {
                node.children[characterIndex] = new TrieNode();
                node.childCount+=1;
            }
            node = node.children[characterIndex];
        }
        node.isEndOfWord = true;
    }

    public String checkForLongestCommonPrefix() {
        String prefix = "";
        TrieNode node = root;
        while(node != null) {
            // branches, end of word - break
            if(node.childCount != 1 || node.isEndOfWord ) {
                break;
            }
            for(int i=0; i<26; i++) {
                if(node.children[i] != null) {
                    prefix = prefix + (char)(i+'a');
                    node = node.children[i];
                    break;
                }
            }
        }
        return prefix;
    }

}
