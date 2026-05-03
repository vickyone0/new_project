import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.Queue;

public class Tree {
    

    class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
    }

    public int maxDepth(TreeNode root){
        if(root == null) return 0;

        int leftDepth = maxDepth(root.left);
        int rightDepth = maxDepth(root.right);

        return 1 + Math.max(rightDepth, leftDepth);
    }

    public boolean isSameTree(TreeNode p, TreeNode q) {
    if (p == null || q == null) return p == q;
    return p.val == q.val 
        && isSameTree(p.left, q.left) 
        && isSameTree(p.right, q.right);
}

    public TreeNode invertTree(TreeNode root){
        if(root == null) return null;

        TreeNode left = invertTree(root.left);
        TreeNode right = invertTree(root.right);
        root.left = right;
        root.right = left;

        return root;
    }

   public List<List<Integer>> levelOrder(TreeNode root){

    if(root == null) return new ArrayList<>();
    List<List<Integer>> result = new ArrayList<>();
    Queue<TreeNode> queue = new ArrayDeque<>();

    queue.offer(root);

    while(!queue.isEmpty()){

        List<Integer> level = new ArrayList<>();

        int size = queue.size();
        
        for(int i = 0; i < size; i++){

            TreeNode node = queue.poll();

            level.add(node.val);

            if(node.left != null) queue.offer(node.left);
            if(node.right != null) queue.offer(node.right);


        }
        result.add(level);
    }
    return result;

   }

   public boolean isValidBst(TreeNode root){

            return validate(root, null,null);
   }

   private boolean validate(TreeNode root, Integer min, Integer max){

        if(root ==null) return true;

        if(min !=null && root.val <= min) return false;
        if(max != null && root.val >= max) return false;

        return validate(root.left, min, root.val) && validate(root.right,root.val,max);


   }

   public TreeNode lowerCommonAncestor(TreeNode root, TreeNode p , TreeNode q){
    
    TreeNode curr = root;

    while(curr != null){

        if(curr.val < p.val && curr.val < q.val) curr = curr.right;
        else if( curr.val > p.val && curr.val > q.val) curr = curr.left;
        else return curr;
    }
    return null;
   }

   public 




}
