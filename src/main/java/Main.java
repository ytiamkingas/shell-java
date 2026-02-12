import java.util.Scanner;
import java.util.Set;
import java.util.HashSet;
import java.io.File;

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
                if (parts.length > 1) {
                    System.out.println(parts[1]);
                }
                continue;
            }

            if (command.equals("type")) {
                if (parts.length < 2) {
                    continue;
                }

                String target = parts[1];

                if (builtIn.contains(target)) {
                    System.out.println(target + " is a shell builtin");
                    continue;
                } 
                
                String pathEnv = System.getenv("PATH");

                if (pathEnv != null) {
                    String[] directories = pathEnv.split(File.pathSeparator);

                    boolean found = false;

                    for (String dir : directories) {
                        File file = new File(dir, target);

                        if (file.exists() && file.isFile() && file.canExecute()) {
                            System.out.println(target + " is " + file.getAbsolutePath());
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println(target + ": not found"); // not found inside PATH
                    }
                } else {
                    System.out.println(target + ": not found"); // PATH variable does not exist
                }

                continue;
            }

            System.out.println(command + ": command not found");
        }

        scanner.close();
    }
}
