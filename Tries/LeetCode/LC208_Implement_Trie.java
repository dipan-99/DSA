package Tries.LeetCode;

import Tries.Basics.TrieNode;

public class LC208_Implement_Trie {
    TrieNode root;

    public LC208_Implement_Trie() {
        root = new TrieNode();
    }

    // Insert - TC = O(length of the word)
    public void insert(String word) {
        TrieNode curr = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (curr.children[idx] == null) {
                curr.children[idx] = new TrieNode();
            }

            curr = curr.children[idx];
        }

        curr.isEnd = true;
    }

    // Search - TC = O(length of the word)
    public boolean search(String word) {
        TrieNode curr = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (curr.children[idx] == null)
                return false;

            curr = curr.children[idx];
        }

        return curr.isEnd;
    }

    // Starting Prefix
    public boolean startsWith(String prefix) {
        TrieNode curr = root;

        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';

            if (curr.children[idx] == null)
                return false;

            curr = curr.children[idx];
        }

        return true;
    }
}
