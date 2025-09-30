package fr.loicp;

import fr.loicp.engine.GroovyLocalEngine;
import fr.loicp.engine.GroovyRequest;
import fr.loicp.engine.GroovyResponse;

import java.util.Arrays;
import java.util.Scanner;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) {
        GroovyLocalEngine engine = new GroovyLocalEngine();
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.print("> ");
                String input = scanner.nextLine();

                if ("quit".equalsIgnoreCase(input)) {
                    break;
                }

                if (input.trim().isEmpty()) {
                    continue;
                }

                GroovyRequest request = new GroovyRequest();
                GroovyResponse process;
                if (input.startsWith("/")) {
                    String[] parts = input.split(" ");
                    String command = parts[0];
                    request.setText(String.join(" ", Arrays.copyOfRange(parts, 1, parts.length)));
                    process = engine.process(command.substring(1), request);
                } else {
                    request.setText(input);
                    process = engine.process(request);
                }
                System.out.println(process.getText());
            }
        }

    }
}
