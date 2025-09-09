/* Input age, print if a person is child (<12), teen (13-19), adult (20-60), senior (>60).*/
import java.util.Scanner;

public class AgeType {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a your Age : ");
        int age = sc.nextInt();

        if(age <=12) {
            System.out.println(" You are a  child");
        } else if(age >=  13&& age < 20) {
            System.out.println("You are a teen");
        } else if(age >=  20&& age <=60) {
            System.out.println(" You are an adult");
        } else {
            System.out.println("You are a senior");
        }
    }
}
