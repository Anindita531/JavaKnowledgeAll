import ArrayCreate.ArrayCreate;
import java.util.Scanner;
public class ArrayInsertion {
    public void Insertion(int position,int array[],int data){
        int n=array.length;
        n++;
        for (int i = n; i >position; i--) {
            array[i]=array[i-1]; 
        }
        array[position]=data;

    }
    public void Insertion(int position,double array[],double data){
        int n=array.length;
        n++;
        for (int i = n; i >position; i--) {
            array[i]=array[i-1]; 
        }
        array[position]=data;

    }
    public void Insertion(int position,String array[],String data){
        int n=array.length;
        n++;
        for (int i = n; i >position; i--) {
            array[i]=array[i-1]; 
        }
        array[position]=data;
    }
    public static void main(String[] args) {
   
        int array[];

    }
    
}
