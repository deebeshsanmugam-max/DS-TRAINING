class solution{
    public boolean isSymmetric(TreeNode root) {
        return checkMirror(root.left, root.right);
    }

    public boolean checkMirror(TreeNode left, TreeNode right) {

        
        if (left == null && right == null) {
            return true;
        }

        
        if (left == null || right == null) {
            return false;
        }

        
        if (left.val != right.val) {
            return false;
        }

        
        return checkMirror(left.left, right.right) &&
               checkMirror(left.right, right.left);
    }
}
