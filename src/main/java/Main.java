import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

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

            System.out.println(command + ": command not found");
        }

        scanner.close();
    }
}
