import java.io.BufferedReader;
import java.io.InputStreamReader;

public class InputBufferedReader {
    public static void main(String[] args) throws Exception {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        System.out.print("Enter your name: ");
        String name = reader.readLine();
        System.out.print("Enter your age: ");
        int age = Integer.parseInt(reader.readLine());
        System.out.println("Hello, " + name + ". You are " + age + " years old.");
    }
}
