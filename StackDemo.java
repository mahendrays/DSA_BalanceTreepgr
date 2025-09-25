package dsa.com;
class MyStack{
class Node{
	int data;
	Node next;
	Node(int data){
		this.data=data;
	}
}
Node top;
int size=0;
public void push(int data) {
	Node n=new Node(data);
	n.next=top;
	top=n;
	size++;
}

public int peek() {
if(top==null) {
	System.out.println("Stack is underflow");
	return 0;
}
return top.data;
}

public int pop() {
	if(top==null) {
		System.out.println("Stack is underflow");
		return 0;
	}	
	int data=top.data;
	top=top.next;
	size--;
	return data;
}
public void display() {
	disp(top);
	System.out.println();
}
private void disp(Node start) {
	if(start==null)
		return;
	System.out.print(start.data+" ");
	disp(start.next);
}
public int size() {
	return size;
}
}
public class StackDemo {

	public static void main(String[] args) {
	 MyStack sd=new MyStack();
	 
	 sd.push(28);
	 sd.push(45);
	 sd.push(98);
	 System.out.println("No.of elements"+sd.size);
	 System.out.println(sd.peek());
	 sd.display();
	 sd.pop();
	 sd.display();
	}

}
