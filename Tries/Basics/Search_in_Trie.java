package Tries.Basics;

public class Search_in_Trie {
    // TC = O(length of the word)
    public boolean search(TrieNode root, String word) {
        TrieNode curr = root;

        for (char ch : word.toCharArray()) {
            int idx = ch - 'a';

            if (curr.children[idx] == null)
                return false;

            curr = curr.children[idx];
        }

        return curr.isEnd;
    }
}
