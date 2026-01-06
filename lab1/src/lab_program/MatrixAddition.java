package lab_program;
import java.util.Scanner;
public class MatrixAddition {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	System.out.print("enter the order N of the matrices:");
	int n=sc.nextInt();
	int[ ][ ]matrix1=new int[n][n];
	int[ ][ ]matrix2=new int[n][n];
	int [ ][ ]result=new int[n][n];
	
	System.out.println("enter elements for matrix1:");
	for(int i=0;i<n;i++) {
		for(int j=0; j<n;j++) {
			System.out.print("elements["+i+"]["+j+"]:");
			matrix1[i][j]=sc.nextInt();
		}
	}
			
	System.out.println("enter elements for matrix2:");
	for(int i=0;i<n;i++) {
		for(int j=0; j<n;j++) {
			System.out.print("elements["+i+"]["+j+"]:");
			matrix2[i][j]=sc.nextInt();
		}
	}
	//adding 
	for(int i=0;i<n;i++) {
		for(int j=0; j<n;j++) {
			result[i][j]=matrix1[i][j]+matrix2[i][j];
		}
	}
	//display
	System.out.println("resultant matrix after addition:");
	for(int i=0;i<n;i++) {
		for(int j=0; j<n;j++) {
			System.out.print(result[i][j]+"\t");
		}
		System.out.print("\n" );
	}
	sc.close();
	}
}
