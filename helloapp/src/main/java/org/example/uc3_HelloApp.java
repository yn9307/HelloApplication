public class uc3_HelloApp {

    public static void main(String[] args) {

        // Default name
        String name = "World";

        // Check if a command-line argument is provided
        if (args.length > 0) {
            name = args[0];  // Take the first argument as name
        }

        // Display greeting
        System.out.println("Hello, " + name + "!");
    }
}