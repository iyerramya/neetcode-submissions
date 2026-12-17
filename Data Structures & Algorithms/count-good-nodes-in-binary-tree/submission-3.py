# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution:
    def goodNodes(self, root: TreeNode) -> int:
        def find_good_nodes(node, max_val):
            if not node:
                return 0
        
            res = 1 if node.val >= max_val else 0
            max_val = max(max_val, node.val)
            
            res += find_good_nodes(node.left, max_val)
            res += find_good_nodes(node.right, max_val)
            return res

        return find_good_nodes(root, root.val)
    
    
    

        