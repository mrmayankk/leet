class Solution:
    def inorderTraversal(self, root: TreeNode | None) -> list[int]:
        ans = []

        def inorder(node):
            if node:
                inorder(node.left)
                ans.append(node.val)
                inorder(node.right)

        inorder(root)
        return ans
 
