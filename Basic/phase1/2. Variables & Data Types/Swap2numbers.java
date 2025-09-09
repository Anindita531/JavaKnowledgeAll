//Exercise
//Swap 2 numbers using a third variable.

public class Swap2numbers{
 
	public static void main(String[] args) {
		int a=5,b=6;
	//before swapping 
	  System.out.println("Before swapping :\n a="+a+" b="+b);
	//without third variable 
		a=a+b;
		b=a-b;
		a=a-b;
	System.out.println("After swapping (without using third variable ):\n a="+a+" b="+b);
		a=2;
		b=3;
 	System.out.println("Before swapping :\n a="+a+" b="+b);
	//with third variable temp
		int temp=a;
		a=b;
		b=temp;
	System.out.println("After swapping ( using third variable temp):\n a="+a+" b="+b);

	}



}