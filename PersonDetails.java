package dsa.com;

public class PersonDetails {
String name;
long mobno;
int age;
PersonDetails(String name,long mobno,int age){
	this.name=name;
	this.mobno=mobno;
	this.age=age;
}
void personInf() {
	System.out.println("Person Name is :"+name);
	System.out.println("Person Mobile Number is : "+mobno);
	System.out.println("Person Age is : "+age);
}
}
