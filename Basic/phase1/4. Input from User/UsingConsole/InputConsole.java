public class InputConsole {
    public static void main(String[] args) {
        java.io.Console console = System.console();
        if (console == null) {
            System.out.println("Console not available.");
            return;
        }
        String name = console.readLine("Enter your name: ");
        String ageStr = console.readLine("Enter your age: ");
        int age = Integer.parseInt(ageStr);
        System.out.println("Hello, " + name + ". You are " + age + " years old.");
    }
}
// Doesn’t work in some IDEs (like Eclipse or IntelliJ) unless run from terminal.