package Tries.Basics;

public class Starting_Prefix_in_Trie {
    public boolean startsWith(TrieNode root, String prefix) {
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
