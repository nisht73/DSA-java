package BST;

import java.util.ArrayList;



public class mergebst {
static class Node {
    int data;
    Node left;
    Node right;

    public Node (int data){
        this.data = data;
        this.left = this.right = null;
    }
    
}

    public static void getInorder(Node root, ArrayList<Integer> arr) {
        if(root == null){
            return;
        }
        getInorder(root.left,arr);
        arr.add(root.data);
        getInorder(root.right, arr);
    }

    public static Node createBst(ArrayList<Integer> arr, int st, int end) {
        if(st > end){
            return null;
        }
        int mid = (st + end )/2;
        Node root = new Node (arr.get(mid));
        root.left = createBst(arr, st, mid-1);
        root.right = createBst(arr, mid+1, end);
        return root;

    }

    public static Node merge(Node root1, Node root2) {
        //step1
        ArrayList<Integer> arr1 = new ArrayList<>();
        getInorder(root1, arr1);
        //step2
        ArrayList<Integer> arr2 = new ArrayList<>();
        getInorder(root2, arr2);
        //step3 - merge the sorted arr
        int i = 0;
        int j = 0;
        ArrayList<Integer> arr = new ArrayList<>();
        while (i<arr1.size() && j<arr2.size()) {
            if (arr1.get(i) <= arr2.get(j)) {
                arr.add(arr1.get(i));
                i++;
            } else {
                arr.add(arr2.get(j));
                j++;
            }
        }

        while (i<arr1.size()) {
            arr.add(arr1.get(i));
            i++;            
        }
        while (j<arr2.size()) {
            arr.add(arr2.get(j));
            j++;            
        }

        //sorted arr -> bst
        return createBst(arr, 0, arr.size()-1);
    }
    public static void preorder(Node root) {
        if(root == null) {
            return;
        }
        System.out.println(root.data + " ");
        preorder(root.left);
        preorder(root.right);

    }
    public static void main(String[] args) {
        Node root1 = new Node(2);
        root1.left = new Node(1);
        root1.right = new Node(4);


        Node root2 = new Node(9);
        root2.left = new Node(3);
        root2.right = new Node(12); 
        
        Node root = merge(root1, root2);
        preorder(root);


    }
}
     