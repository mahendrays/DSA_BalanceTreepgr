package dsa.com;

import java.util.LinkedList;
import java.util.Queue;

class BTree{
	 class Node{
		 int data;
		 Node left;
		 Node right;
		Node(int data){
			this.data=data;
		}
	 }
	 Node root;
	 boolean add(int data)
	 {
		 Node n=new Node(data);
		 if(root==null) {
			 root=n;
			 return true;
		 }
		 Node t=root;
		 while(true) {
			 if(data<t.data) {
				 if(t.left==null) {
					 t.left=n;
					 return true;
				 }
				 t=t.left;
			 }
			 else if(data>t.data) {
				 if(t.right==null) {
					 t.right=n;
					 return true;
				 }
				 t=t.right;
			 }
			 else 
				 return false;
		 }
	 } 
	void printInorder() {
		System.out.println("Inorder: ");
		inorder(root);
		System.out.println();
	}
	void inorder(Node rt) {
		if(rt==null)
			return;
		inorder(rt.left);
		System.out.print(" "+rt.data);
		inorder(rt.right);
	}
	void printpreorder() {
		System.out.println("preorder: ");
		preorder(root);
		System.out.println();
	}
	void preorder(Node rt) {
		if(rt==null)
			return;
		System.out.print(" "+rt.data);
		preorder(rt.left);
		preorder(rt.right);
	}
	void printpostorder() {
		System.out.println("postorder: ");
		postorder(root);
		System.out.println();
	}
	void postorder(Node rt) {
		if(rt==null)
			return;
		postorder(rt.left);
		postorder(rt.right);
		System.out.print(" "+rt.data);
	}
	 public int height() {
	        return getHeight(root);
	    }

	    private int getHeight(Node rt) {
	        if (rt == null)
	            return 0;
	        int leftHeight = getHeight(rt.left);
	        int rightHeight = getHeight(rt.right);
	        return 1 + Math.max(leftHeight, rightHeight);
	    }
	    
	    //No of Nodes in the tree 
	    public int noOfNodes() {
	        return noOfNodes(root);
	    }

	    private int noOfNodes(Node rt) {
	        if (rt == null)
	            return 0;
	        return noOfNodes(rt.left) + noOfNodes(rt.right) + 1;
	    }
	    
	    //NoOfLeafNodes in the tree
	    public int noOfLeafNodes() {
	        return noOfLeafNodes(root);
	    }

	    private int noOfLeafNodes(Node rt) {
	        if (rt == null)
	            return 0;
	        if (rt.left == null && rt.right == null)
	            return 1;
	        return noOfLeafNodes(rt.left) + noOfLeafNodes(rt.right);
	    }
	    
	    //Delete Node from tree
	    public boolean delete(int data) {
	        root = deleteNode(root, data);
	        return true;
	    }

	    private Node deleteNode(Node root, int data) {
	        if (root == null) return null;

	        if (data < root.data) {
	            root.left = deleteNode(root.left, data);
	        } else if (data > root.data) {
	            root.right = deleteNode(root.right, data);
	        } else {
	            // Node found
	            // Case 1: No child
	            if (root.left == null && root.right == null) {
	                return null;
	            }
	            // Case 2: One child
	            else if (root.left == null) {
	                return root.right;
	            } else if (root.right == null) {
	                return root.left;
	            }
	            // Case 3: Two children
	            Node Min = findMin(root.right);  // Find inorder successor
	            root.data = Min.data;  // Replace data
	            root.right = deleteNode(root.right, Min.data);  // Delete successor
	        }
	        return root;
	    }

	    private Node findMin(Node root) {
	        while (root.left != null)
	            root = root.left;
	        return root;
	    }
	    
	    
	    public int  minValue() {
	    	Node rt=root;
	    	while (rt.left!=null){
	    		rt=rt.left;
	    	}
	    	return rt.data;
	    }
	    public int  maxValue() {
	    	Node rt=root;
	    	while (rt.right!=null){
	    		rt=rt.right;
	    	}
	    	return rt.data;
	    }
	    
	    public int sum() {
	        return sumOfNodes(root);
	    }
	    private int sumOfNodes(Node rt) {
	    	if(rt==null)
	    		return 0;
	    	return sumOfNodes(rt.left)+sumOfNodes(rt.right)+rt.data;
	    }
	    
	    public boolean search(int key) {
	    	return search(root,key);
	    }
	    private boolean search(Node rt,int key) {
	    	if(rt==null)
	    		return false;
	    	if(rt.data==key)
	    		return true;
	    	if(key<rt.data)
	    		return search(rt.left,key);
	    	else
	    		return search(rt.right,key);
	    }
	    
	    //BFS
	    public void levelOrder() {
	    	if(root==null) return;
	    	Queue<BTree.Node> q=new LinkedList<BTree.Node>();
	    	q.add(root);
	    	while(!q.isEmpty()) {
	    		Node n=q.poll();
	    		System.out.println(n.data+" ");
	    		if (n.left!=null)
	    			q.add(n.left);
	    		if(n.right!=null)
	    			q.add(n.right);
	    	}
	    }
	}
 
 
public class BalanceTree {

	public static void main(String[] args) {
	BTree bt=new BTree();
	bt.add(25);
	bt.add(18);
	bt.add(38);
	bt.add(25);
	bt.add(22);
	bt.add(30);
	bt.add(15);
	bt.add(42);
bt.printInorder();
bt.printpreorder();
bt.printpostorder();
System.out.println("Length (Height) of the tree: " + bt.height());
System.out.println("Number of Nodes are "+bt.noOfNodes());
System.out.println("Number of Nodes are "+bt.noOfLeafNodes());
bt.delete(22);
bt.printInorder();
System.out.println("minimum value of tree " +bt.minValue()); 
System.out.println("max value of tree " +bt.maxValue()); 
System.out.println("sum of nodes is " +bt.sum());
System.out.println("the given number is " +bt.search(30)); 
System.out.println("the given number is " +bt.search(100));
 bt.levelOrder();
	}

}
