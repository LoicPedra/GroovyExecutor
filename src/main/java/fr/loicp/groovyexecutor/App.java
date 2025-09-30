package fr.loicp.groovyexecutor;

import fr.loicp.groovyexecutor.engine.GroovyLocalEngine;
import fr.loicp.groovyexecutor.engine.GroovyRequest;
import fr.loicp.groovyexecutor.engine.GroovyResponse;
import fr.loicp.groovyexecutor.telegram.Bot;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

import java.util.Scanner;

public class App 
{
    public static void main( String[] args ) {
        try (Scanner scanner = new Scanner(System.in)) {
            GroovyLocalEngine engine = new GroovyLocalEngine();

            System.out.print("Telegram bot token (leave empty if you don't want this feature): ");
            String token = scanner.nextLine();
            System.out.println();

            if (!token.trim().isEmpty()) {
                Thread thread = new Thread(() -> {
                    try {
                        TelegramBotsApi botsApi = new TelegramBotsApi(DefaultBotSession.class);
                        botsApi.registerBot(new Bot("Bot", token, engine));
                    } catch (TelegramApiException e) {
                        System.out.println("Telegram bot will not be supported : " + e.getMessage());
                    }
                });

                thread.start();
            }

            handleUserCommand(scanner, engine);
        }
    }

    private static void handleUserCommand(Scanner scanner, GroovyLocalEngine engine) {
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
            request.setText(input);
            GroovyResponse process = engine.process(request);
            System.out.println(process.getText());
        }
    }
}
