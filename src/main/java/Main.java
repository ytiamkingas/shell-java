import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        Set<String> builtIn = new HashSet<>();
        builtIn.add("exit");
        builtIn.add("echo");
        builtIn.add("type");


        while (true) {
            System.out.print("$ ");

            String userInput = scanner.nextLine();
            String[] parts = userInput.split(" ", 2);
            String command = parts[0];


            if (command.equals("exit")) {
                break;
            }

            if (command.equals("echo")) {
                System.out.println(parts[1]);
                continue;
            }

            if (command.equals("type")) {
                if (builtIn.contains(parts[1])) {
                    System.out.println(parts[1] + " is a shell builtin");
                } else {
                    System.out.println(parts[1] + ": not found");
                }
                continue;
            }

            System.out.println(command + ": command not found");
        }

        scanner.close();
    }
}
