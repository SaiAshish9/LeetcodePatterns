import java.util.*;

class TrieNode {
    boolean isEndOfWord;
    TrieNode[] children;

    TrieNode() {
        children = new TrieNode[26];
    }
}

public class Main {


    private static void insert(TrieNode root, String word) {
        TrieNode trie = root;
        char[] chars = word.toCharArray();
        for (char ch: chars) {
            int index = ch - 'a';
            if (trie.children[index] == null) {
                trie.children[index] = new TrieNode();
            }
            trie = trie.children[index];
        }
        trie.isEndOfWord = true;
    }

    private static boolean search(TrieNode root, String word) {
        TrieNode trie = root;
        char[] chars = word.toCharArray();
        for (char ch: chars) {
            int index = ch - 'a';
            if (trie.children[index] == null) {
                return false;
            }
            trie = trie.children[index];
        }
        return trie.isEndOfWord & trie != null;
    }

    private static boolean startsWith(TrieNode root, String word) {
        TrieNode trie = root;
        char[] chars = word.toCharArray();
        for (char ch: chars) {
            int index = ch - 'a';
            if (trie.children[index] == null) {
                return false;
            }
            trie = trie.children[index];
        }
        return true;
    }     
    
    public static void main(String[] args) {
        TrieNode trie = new TrieNode();
        insert(trie, "appl");
        insert(trie, "apple");
        System.out.println(search(trie, "app"));
        System.out.println(startsWith(trie, "app"));
        System.out.println(search(trie, "apple"));
        System.out.println(search(trie, "apples"));
    }
    
}
