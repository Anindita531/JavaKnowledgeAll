package ArrayCreate;
import java.util.Scanner;
public class ArrayCreate {
    
    static void Array(int array[]){
        System.out.println("Array Created =");
        for (int index = 0; index < array.length; index++) {
            System.out.println("Array["+index+"] = "+array[index]);
        }
    }
     static void Array(double array[])
    {
        System.out.println("Array Created ="+array);
        for (int index = 0; index < array.length; index++) {
            System.out.println("Array["+index+"] = "+array[index]);
        }
    }
    static void Array(String array[])
    {
        System.out.println("Array Created =");
        for (int index = 0; index < array.length; index++) {
            System.out.println("Array["+index+"] = "+array[index]);
        }
    }
    public static void main(String[] args) {
        //User input for Size of  Array 
        Scanner sc=new Scanner(System.in);
        int n;
        System.out.println("Enter size of your array : ");
        n=sc.nextInt();
        int array[]=new int[n];
        for (int index = 0; index < array.length; index++) {
            System.out.println("Enter "+index+"th element : ");
            array[index]=sc.nextInt();
        }
        Array(array);
        }
    }

