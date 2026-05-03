package new_project;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BinaryTree1 {

    public static int sizeOfTree(BinaryNode root){

        if (root == null) return 0;

        int ls = sizeOfTree(root.left);
        int rs = sizeOfTree(root.right);

        int ms = ls + rs + 1;

        return ms;
    }

    public static int maxOfTree(BinaryNode root){

        if(root == null) return Integer.MIN_VALUE;

        int lMax = maxOfTree(root.left);
        int rMax = maxOfTree(root.right);

        int cMax = Math.max(lMax, rMax);

        int mMax = Math.max(root.val,cMax);

        return mMax;

    }

    public static int sumOfTree(BinaryNode root){

        if(root == null) return 0;

        int lSum = sumOfTree(root.left);
        int rSum = sumOfTree(root.right);

        int tSum = lSum + rSum + root.val;

        return tSum;
    }

    public static Boolean isPresent(BinaryNode root, int key){

        if(root == null) return false;

        if (root.val == key) return true;

        Boolean lBoolean = isPresent(root.left, key);
        Boolean rBoolean = isPresent(root.right, key);

        if (lBoolean || rBoolean) return true;

        return false;
    }

    public static Boolean pathOfVal(BinaryNode root, int key, ArrayList<Integer> path){

        if(root == null) return false;

        if(root.val == key) {
            path.add(root.val);
            return true;
        }

        Boolean lBoolean = pathOfVal(root.left, key, path);
        Boolean rBoolean = pathOfVal(root.right, key, path);

        if(lBoolean || rBoolean){
            path.add(root.val);
            return true;
        }
        
        return false;
        
    }

    public static int lCA(BinaryNode root, int key1, int key2){

        ArrayList<Integer> array1 = new ArrayList();
        ArrayList<Integer> array2 = new ArrayList();

        pathOfVal(root, key1, array1);
        pathOfVal(root, key2, array2);

        int i = array1.size() -1;
        int j = array2.size() -1;
        
        int lca = 0;
        while( i>0 && j > 0){

            if(array1.get(i) == array2.get(j)){
                i--;
                j--;
            }else{

                lca = array1.get(i +1);
                break;
 
            }

        }
        return lca;
    }

    public static void inOrder(BinaryNode root){

        if(root == null) return;

        inOrder(root.left);
        System.out.println(root.val);
        inOrder(root.right);
    }

    public static void preOrder(BinaryNode root) {

        if(root == null) return;

        System.out.println(root.val);
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void postOrder(BinaryNode root) {

        if(root == null) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.val);
    }

    public static void levelOrder(BinaryNode root) {

        Queue<BinaryNode> q = new LinkedList<>();

        q.add(root);

        while( q.size() > 0) {

            BinaryNode fnt = q.remove();

            System.out.println(fnt.val);
            if(fnt.left != null){
                q.add(fnt.left);
            }
            if(fnt.right != null){
                q.add(fnt.right);
            }
        }
    }



    public static void main(String[] args) {
        

        BinaryNode a = new BinaryNode(1);
        BinaryNode b = new BinaryNode(2);
        BinaryNode c = new BinaryNode(3);
        BinaryNode d = new BinaryNode(4);
        BinaryNode e = new BinaryNode(5);
        BinaryNode f = new BinaryNode(6);
        BinaryNode g = new BinaryNode(7);
        BinaryNode h = new BinaryNode(8);
        BinaryNode i = new BinaryNode(9);
        BinaryNode j = new BinaryNode(10);

        a.left = b;
        a.right = c;
        b.left = d;
        b.right = e;
        c.left = f;
        c.right = g;
        d.left = h;
        d.right =i;
        e.left = j;

        int sizeOfBTree = sizeOfTree(a);
        int mMax = maxOfTree(a);
        int tSum = sumOfTree(a);
        Boolean valPresent =isPresent(a, 11);

        ArrayList path = new ArrayList<>();

        pathOfVal(a, 10, path);

        int lca = lCA(a, 6, 10);
   
        //postOrder(a);

        levelOrder(a);

        //System.out.println(lca);





    }
    
}
