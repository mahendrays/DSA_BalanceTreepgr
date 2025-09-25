package dsa.com;
class MyQ{
class Node{
	int data;
	Node next;
	Node prev;
	Node(int data){
		this.data=data;
	
	}
}
int size=0;
Node rear,front;
void enqueue(int data) {
Node n=new Node(data);
if(front==null) {
	front=rear=n;
}
else {
	rear.next=n;
	n.prev=rear;
	rear=n;
}
size++;
}
int dequeue() {
	if(front==null) 
		throw new IndexOutOfBoundsException("Q is empty");
	size --;
	int data=front.data;
	front=front.next;
	front.prev=null;
	return data;
}
void display() {
	Node temp=front;
	while(temp!=null) {
		System.out.print(temp.data);
		if(temp.next!=null)
			System.out.print(" ");
		temp=temp.next;
				
	}
}
}
public class ImplementQusingDLL {
	public static void main(String[] args) {
	MyQ m=new MyQ();
	m.enqueue(2);
	m.enqueue(3);
	m.enqueue(4);
	m.enqueue(5);
	m.enqueue(6);
	m.enqueue(7);
	m.dequeue();
	m.display();
 
}
}