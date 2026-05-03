package new_project;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;



class BinaryNode{
    int val;
    BinaryNode left;
    BinaryNode right;

    BinaryNode(int val) {
        this.val = val;
        this.left = null;
        this.right = null;
    }
}

public class BinaryTree {


    public static int  sizeOfBinaryTree(BinaryNode root){

        if (root == null) return 0;

        int ls = sizeOfBinaryTree(root.left);
        int rs = sizeOfBinaryTree(root.right);

        int ms = ls + rs + 1;

        return ms;
    }

    public static int maxValue(BinaryNode root) {
        if (root == null) return Integer.MIN_VALUE;

        int lMax = maxValue(root.left);
        int rMax = maxValue(root.right);
        int cMax = Math.max(lMax,rMax);
        int mMax = Math.max(cMax, root.val);

        return mMax;
    }

    public static Boolean isPresent(BinaryNode root, int key){
        if (root == null) return false;
        if (root.val == key) return  true;

        Boolean lans = isPresent(root.left, key);
        Boolean rans = isPresent(root.right, key);

        if (lans || rans) return true;
        return false;
    }

    public static Boolean pathOfNode(BinaryNode root, int key, ArrayList<Integer> path){


        if (root == null) {
            return false;
        }  

        if (root.val == key){
            path.add(root.val);
            return true;
        }

        Boolean lans = pathOfNode(root.left, key, path);
        Boolean rans = pathOfNode(root.right, key, path);

        if(lans || rans){
            path.add(root.val);
            return true;
        }
        return false;

    }

    public static int lca(BinaryNode root,int n1, int n2){

        ArrayList<Integer> path1 = new ArrayList<>();
        ArrayList<Integer> path2 = new ArrayList<>();

        pathOfNode(root, n1, path1);
        pathOfNode(root, n2, path2);

        int i = path1.size() -1;
        int j = path2.size() -1;
        
        int lca = 0;
        while (i>=0 && j>=0){
            if(path1.get(i) == path2.get(j)){
                i--;
                j--;
            }else {
                lca = path1.get(i+1);
                break;

            }
        }

        System.out.println(lca);

        return lca;

    }

    public static void inOrder(BinaryNode root){
        
        if (root == null) return;
        inOrder(root.left);
        System.out.println(root.val +" ");
        inOrder(root.right);
    }

    public static void preOrder(BinaryNode root){

        if(root == null) return;

        System.out.println(root.val);
        preOrder(root.left);
        preOrder(root.right);
    }

    public static void lastOrder(BinaryNode root) {

        Queue<BinaryNode> q = new LinkedList();

        q.add(root);

        while (q.size()>0){
            
            BinaryNode fnt = q.remove();

            System.out.println(fnt.val);

            if (fnt.left != null) {
                q.add(fnt.left);
            }

            if (fnt.right != null){
                q.add(fnt.right);
            }
        }
    }

    public static void lastOrderLineGap(BinaryNode root) {

        Queue<BinaryNode> q = new LinkedList();

        q.add(root);

        while (q.size()>0){
            
            int s = q.size();
            while(s>0){
                BinaryNode fnt = q.remove();

            System.out.println(fnt.val);

            if (fnt.left != null) {
                q.add(fnt.left);
            }

            if (fnt.right != null){
                q.add(fnt.right);
            }

            s--;
            }
            System.err.println();
        }
    }

    public static void postOrder(BinaryNode root){
        
        if(root == null) return;

        postOrder(root.left);
        postOrder(root.right);
        System.out.println(root.val);
    }
    

    public static void main(String[] args) {

        BinaryNode a = new BinaryNode(1);
        BinaryNode b = new BinaryNode(2);
        BinaryNode c = new BinaryNode(3);
        BinaryNode d = new BinaryNode(4);

        a.left =b;
        a.right = c;
        c.left = d;

        //int sizeOfBinaryTree = sizeOfBinaryTree(a);

        //System.out.println(sizeOfBinaryTree);

        //int maxValue = maxValue(a);

        //System.out.println(maxValue);

        //Boolean valuePresent = isPresent(a, 5);

        //System.out.println(valuePresent);

        //ArrayList path = new ArrayList<>();

        //pathOfNode(a, 2, path);

        //System.out.println(path);

        //lca(a, 2, 5);
        //inOrder(a);

        lastOrder(a);
        lastOrderLineGap(a);
    }
}
