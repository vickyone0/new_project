package new_project;

class BinarySearchNode{

    int val;
    BinarySearchNode left;
    BinarySearchNode right;

    public BinarySearchNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
    

}
public class BinarySearchTree1 {

    public static int sumBST(BinarySearchNode root){

        if (root == null){
            return 0;
        }

        int lans = sumBST(root.left);
        int rans = sumBST(root.right);

        return lans + rans + root.val;
    }
    
    public static int sizeBST(BinarySearchNode root){

        if (root == null){
            return 0;
        }

        int lSize = sizeBST(root.left);
        int rSize = sizeBST(root.right);

        return lSize + rSize + 1;
    }

    public static int maxBST(BinarySearchNode root) {
        
        if (root == null) return Integer.MIN_VALUE;

        while(root.right != null){
            root = root.right;
        }

        return root.val;
    }

    public static int minBST(BinarySearchNode root){

        if (root == null) return Integer.MAX_VALUE;

        while(root.left != null){
            root = root.left;
        }

        return root.val;

    }

    public static boolean isPresent(BinarySearchNode root, int key){

        if(root == null) return false;

        if(root.val == key){

            return true;

        }

        if(root.val > key){
            return isPresent(root.left, key);
        }else {
            return isPresent(root.right, key);
        }
    }

    public static int lcaBST(BinarySearchNode root, int n1, int n2){

        BinarySearchNode curr = root;

        while(curr != null){
            if (curr.val > n1 && curr.val > n2){
                curr = curr.left;
            }else if (curr.val < n1 && curr.val < n2){
                curr = curr.right;
            }else {
                return curr.val;
            }
        }
        return root.val;
    }

    public static boolean isBST(BinarySearchNode root){

        return isBSTHelper(root,Long.MIN_VALUE,Long.MAX_VALUE);
    }

    public static boolean isBSTHelper(BinarySearchNode root, long lowerlimit, long upperlimit){

        if (root == null){
            return true;
        }

        if (root.val >upperlimit || root.val < lowerlimit){
            return false;
        }

        boolean lans = isBSTHelper(root.left, lowerlimit, root.val-1);
        boolean rans = isBSTHelper(root.right, root.val+1, upperlimit);

        return lans&&rans;

    }

    public static BinarySearchNode insertOnBST(BinarySearchNode root, int key){

        if (root == null){
            return new BinarySearchNode(key);
        }

        if (root.val > key){
            root.left = insertOnBST(root.left, key);
        }else{
            root.right = insertOnBST(root.right, key);
        }
        return root;
    }

    public static BinarySearchNode removeOnBST(BinarySearchNode root, int key){

        if (root == null) return null;
        
        if (root.val > key){

            BinarySearchNode lans = removeOnBST(root.left, key);
            root.left = lans;
        } else if(root.val < key) {
            BinarySearchNode rans = removeOnBST(root.right, key);
            root.right = rans;
        }
        if (root.val == key){
            if (root.left == null || root.right == null){
                return root.left == null? root.right:root.left;
            }
            int replaceVal = maxBST(root.left);
            root.val = replaceVal;

            root.left =removeOnBST(root.left, replaceVal);
        }

        return root;


    }

    public static void main(String[] args) {


        BinarySearchNode a = new BinarySearchNode(1);
        BinarySearchNode b = new BinarySearchNode(2);
        BinarySearchNode c = new BinarySearchNode(3);
        BinarySearchNode d = new BinarySearchNode(4);

        a.left =b;
        a.right = c;
        c.left = d;
        
        int sum = sumBST(a);
        int size = sizeBST(a);
        int max = maxBST(a);
        int min = minBST(a);
        boolean isPres = isPresent(a, min);
        int lca = lcaBST(a, min, min);
        boolean isBST = isBST(a);
        BinarySearchNode afterInsert = insertOnBST(a, 7);
        BinarySearchNode afterRemove = removeOnBST(a, 7);








        
    }
}
