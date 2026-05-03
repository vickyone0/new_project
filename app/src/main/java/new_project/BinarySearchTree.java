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

public class BinarySearchTree {




    public static int sumBST(BinarySearchNode root){

        if (root == null) {
            return 0;
        }

        int ls = sumBST(root.left);
        int rs = sumBST(root.right);

        return ls + rs + root.val;
    }


    public static int sizeBST(BinarySearchNode root){

        if (root== null) 
            return 0;
         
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

    public static int minBST(BinarySearchNode root) {
        if (root == null) return 0;

        while( root.left != null) {
            root = root.left;
        }
        return root.val;
    }

    public static boolean isPresent(BinarySearchNode root, int key){

        if (root == null) return false;
        if (root.val == key) return true;

        if (root.val > key) {
            return isPresent(root.left, key);
        } else return isPresent(root.right, key);
    }

    public static BinarySearchNode LCABst(BinarySearchNode root, int n1, int n2){

        BinarySearchNode curr = root;

        while(curr != null){
            if (curr.val > n1 && curr.val > n2){
                curr = curr.left;
            }else if (curr.val < n1 && curr.val < n2){
                curr = curr.right;
            }else {
                return curr;
            }
        }
        return null;
    }

    public static boolean isTreeBst(BinarySearchNode root){
        return isBstHelper(root,Long.MIN_VALUE, Long.MAX_VALUE);
    }
    
    public static boolean isBstHelper(BinarySearchNode root, long lowerlimit, long upperlimit){

        if (root == null) {
            return true;
        }

        if(root.val > upperlimit || root.val < lowerlimit){
            return false;
        }

        boolean lans = isBstHelper(root.left, lowerlimit, root.val-1);
        boolean rans = isBstHelper(root.right, root.val + 1, upperlimit);
        return lans&&rans;
    }

    public static BinarySearchNode insertInBST(BinarySearchNode root, int key){

        if (root == null){
            return  new BinarySearchNode(key);
        }

        if (root.val > key ){
            root.left = insertInBST(root.left, key);

        }
        else {
            root.right = insertInBST(root.right, key);
        }

        return root;
    }

    public static BinarySearchNode removeFromBST(BinarySearchNode root , int key){

        if (root == null) return null;

        if (root.val > key){
            
            BinarySearchNode lans = removeFromBST(root.left, key);
            root.left = lans;
        }
        if (root.val < key){
            BinarySearchNode rans = removeFromBST(root.right, key);
            root.right = rans;
        }
        if (root.val == key){
            if (root.left == null || root.right == null){
                return root.left==null?root.right:root.left;
            }
            int replaceVal = maxBST(root.left);
            root.val = replaceVal;

            root.left = removeFromBST(root.left, replaceVal);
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
        int maxVal = maxBST(a);
        int minVal = minBST(a);
        boolean isPre = isPresent(a, 3);
        BinarySearchNode node = LCABst(a, 7, 3);
        boolean isbst = isTreeBst(a);
        BinarySearchNode f = insertInBST(a, 8);
        
        System.out.println(f);
     }

    
}
