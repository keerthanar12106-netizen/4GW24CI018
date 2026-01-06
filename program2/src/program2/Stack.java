
package program2;
import java.util.Scanner;
//stack class
class Stack{
	private int maxsize=10;
	private int[ ] stackArray;
	private int top;
//constructor
	public Stack( ) {
		stackArray=new int[maxsize];
		top=-1;
	}
//push
	public void push(int value) {
		if(top==maxsize-1) {
			System.out.println("stack overflow!cannot push"+value);
		}
		else {
			stackArray[++top]=value;
			System.out.println(value+"pushed to stack");
		}
	}
//pop
	public int pop( ) {
		if(top==-1) {
			System.out.print("stack underflow!stack is empty");
			return-1;
		}
		else {
			int value=stackArray[top--];
			System.out.println(value+"popped from stack");
			return value;
		}
	}
	//display
	public void display( ) {
		if(top==-1) {
			System.out.println("stack is empty");
			}
		else {
			System.out.println("stack elements are:");
			for(int i=top; i>=0;i--) {
				System.out.println(stackArray[i]);
			}
		}
	}
}
public class stack{
	public static void main(String[] args) {
		Stack stack=new Stack( );
		Scanner sc=new Scanner(System.in);
		int choice,value;
		do {
			System.out.println("\n-----stack operation menu------");
			System.out.println("1.push");
			System.out.println("2.pop");
			System.out.println("3. display");
			System.out.println("4. exit");
			System.out.println("enter your choice:");
			choice=sc.nextInt() ;
			switch(choice) {
			 case 1:
				System.out.println("enter the value to push:");
			    value=sc.nextInt();
			    stack.push(value);
			    break;
				   stack.pop( );
				   break;
			   case 3:
				   stack.display( );
				   break;
			   case 4:
				   System.out.println("exiting the program");
				   break;
				   
				  default:
					  System.out.println("invalid choice!");
					  } 
			}
		while(choice!=4);
		sc.close( );
	}

}

