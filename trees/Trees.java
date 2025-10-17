import java.util.*;
// import java.lang.*;
class Trees {
    public static void main(String[] args)  {
        int arr[] = {10,7,11,18,4,6,1};
        Node root = new Node(arr[0]);
        BinaryTree BT = new BinaryTree(root);
        int i=1;
        while(i<arr.length){
            BT.addNode(arr[i]);
            i++;
        }
        System.out.println("InOrder------");
        BT.inOrder(root);
        System.out.println("\nPreOrder------");
        BT.preOrder(root);
        System.out.println("\nPostOrder------");
        BT.postOrder(root);
        System.out.println("\nLevel Order Traversal");
        BT.levelOrder(root);
        System.out.println("total nodes count "+Integer.toString(BT.totalNoOfNodes(root)));
        System.out.println("total sum of nodes "+Integer.toString(BT.sumOfNodes(root)));
        System.out.println("height of tree "+Integer.toString(BT.heightOfTree(root)));
        System.out.println("diameter of tree "+Integer.toString(BT.diameter(root)));
        System.out.println("diameter of tree optimized "+Integer.toString(BT.diameterOptimized(root).dia));
    }
}

class Node {
        Node left = null;
        Node right = null;
        int val;

        public Node(int val) {
            this.val = val;
        }
    }

class BinaryTree{
    Node root = null;
    public BinaryTree(Node node){
        this.root=node;
    }
    public void addNode(int val){
        Node node = new Node(val);
        Node curr = this.root;
        Node parent = null;
        while(curr!=null){
            parent =curr;
            if(curr.val > val){
                curr=curr.left;
            }
            else if(curr.val < val){
                curr=curr.right;
            }
            else{
                return ;
            }
        }
        if(parent.val>val){
            parent.left =node;
        }
        else{
            parent.right=node;
        }
    }
    public void inOrder(Node root){
        if(root==null){
            return ;
        }
        inOrder(root.left);
        System.out.print(root.val+" ");
        inOrder(root.right);
    }
    public void preOrder(Node root){
        if(root==null) return ;
        System.out.print(root.val+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public void postOrder(Node root){
        if(root==null) return ;
        postOrder(root.left);
        postOrder(root.right);
        System.out.print(root.val+" ");
    }
    public void levelOrder(Node root){
        Queue<Node> q= new LinkedList<>();
        q.add(root);
        q.add(null);
        while(!q.isEmpty()){
            Node curr = q.remove();
            if(curr==null){
                System.out.println();
                if(!q.isEmpty()){
                    q.add(null);
                }
                else{break;}
            }
            else{
                System.out.print(curr.val+" ");
                if(curr.left !=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
        }
    }
    public boolean search(int val){
        Node curr = root;
        while(curr!=null){
            if(curr.val == val){
                return true;
            }
            if(curr.val>val){
                curr=curr.left;
            }
            else{
                curr=curr.right;
            }
        }
        return false;
    }
    public int totalNoOfNodes(Node root){
        int l=0;
        int r=0;
        if(root.left!=null) l= totalNoOfNodes(root.left);
        if(root.right!=null) r= totalNoOfNodes(root.right);
        return l+1+r;
    }
    public int sumOfNodes(Node root){
        if(root==null) return 0;
        return sumOfNodes(root.left)+root.val+sumOfNodes(root.right);
    }
    public int heightOfTree(Node root){
        if(root==null) return 0;
        return 1+Math.max(heightOfTree(root.left),heightOfTree(root.right));
    }
    public int diameter(Node root){// max of left diameter,rightdiameter,heightOfNode
        if(root==null) return 0;
        int l = diameter(root.left);
        int r = diameter(root.right);
        return Math.max(l,Math.max((heightOfTree(root.left)+heightOfTree(root.right)+1),r));
    }
    public TreeInfo diameterOptimized(Node root){
        if(root==null) return new TreeInfo(0,0);

        TreeInfo left = diameterOptimized(root.left);
        TreeInfo right = diameterOptimized(root.right);
        int myHeight = Math.max(left.ht,right.ht)+1;
        int myDia = Math.max(Math.max(left.dia,right.dia),left.ht+right.ht+1);
        return new TreeInfo(myDia,myHeight);
    }
}
class TreeInfo{
    int dia;
    int ht;
    public TreeInfo(int dia,int ht){
        this.dia = dia;
        this.ht = ht;
    }
}
