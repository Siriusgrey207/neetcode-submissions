# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def maxPathSum(self, root: Optional[TreeNode]) -> int:
        res = [root.val]

        # returns the max path sum without splitting
        def dfs(root):
            if not root:
                return 0
            
            leftMax = dfs(root.left)
            rightMax = dfs(root.right)

            # The max values could be less than zero. We are not interested in such values
            leftMax = max(leftMax, 0)
            rightMax = max(rightMax, 0)

            # Compute the max path sum with splitting
            res[0] = max(res[0], root.val + leftMax + rightMax)

            # And return the max path sum without splitting
            return root.val + max(leftMax, rightMax)
        
        dfs(root)
        return res[0]
            
