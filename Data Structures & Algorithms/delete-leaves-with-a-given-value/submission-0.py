# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def removeLeafNodes(self, root: Optional[TreeNode], target: int) -> Optional[TreeNode]:

        def dfs(node: Optional[TreeNode], target: int):
            if not node:
                return False
            
            # Handle the left branch
            deleteLeft = dfs(node.left, target)
            if (deleteLeft):
                node.left = None

            # Then handle the right branch
            deleteRight = dfs(node.right, target)
            if deleteRight:
                node.right = None

            # At the end, handle the current node
            isLeaf = node.left == None and node.right == None
            if isLeaf and target == node.val:
                return True
        
        deleteRoot = dfs(root, target)
        if deleteRoot:
            return None
        else:
            return root
        