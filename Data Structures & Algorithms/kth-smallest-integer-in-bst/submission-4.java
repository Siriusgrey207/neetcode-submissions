/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {
    public int kthSmallest(TreeNode root, int k) {
        LinkedList<TreeNode> nodes = new LinkedList<>();
        TreeNode curr = root;
        while (!nodes.isEmpty() || curr != null) {
            while (curr != null) {
                nodes.push(curr);
                curr = curr.left;
            }
            curr = nodes.pop();
            k -= 1;
            if (k == 0) return curr.val;
            curr = curr.right;
        }
        return -1;
    }
}
