package dsa.com;
 class MyTree{
	 class Node{
	 int data;
	 Node left;
	 Node right;
	 Node(int data){
		this.data=data; 
	 }
	}
	 Node root;
	 void printInorder() {
		 System.out.println("Inorder: ");
		 inorder(root);
		 System.out.println( );
	 }
	 void inorder(Node rt) {
		 if(rt==null) 
			 return;
			 inorder(rt.left);
			 System.out.print(" "+ rt.data);//Visit root at middle
			 inorder(rt.right);
	 }
	 void printPostorder() {
		System.out.println("postOrder: "); 
		Postorder(root);
		 System.out.println( );
	 }
	 void Postorder(Node rt) {
		 if(rt==null) 
			 return;
		 Postorder(rt.left);
		    Postorder(rt.right);
		    System.out.print(" "+ rt.data); // Visit root last
	 }
	 void printPreorder() {
			System.out.println("PreOrder: "); 
			Preorder(root);
			 System.out.println( );
		 }
		 void Preorder(Node rt) {
			 if(rt==null) 
				 return;
			 System.out.print(" "+ rt.data); // Visit root first
			    Preorder(rt.left);
			    Preorder(rt.right);
		 }
 }
public class CreateTree {
public static void main(String[] args) {
	MyTree mt=new MyTree();
	mt.root=mt.new Node(28);
	mt.root.left= mt.new Node(56);
	mt.root.right=mt.new Node(78);
	mt.root.left.left=mt.new Node(39);
	mt.root.left.right=mt.new Node(34);
	mt.root.right.left=mt.new Node(26);
	mt.root.right.right=mt.new Node(75);
	
	mt.printInorder();
	mt.printPostorder();
	mt.printPreorder();
}
}
