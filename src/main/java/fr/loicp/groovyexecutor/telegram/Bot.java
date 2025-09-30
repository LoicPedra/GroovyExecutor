package fr.loicp.groovyexecutor.telegram;

import fr.loicp.groovyexecutor.engine.GroovyLocalEngine;
import fr.loicp.groovyexecutor.engine.GroovyRequest;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.User;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.Date;

public class Bot extends TelegramLongPollingBot {

    private final String name;
    private final GroovyLocalEngine engine;
    private final Date startDate = new Date();

    public Bot(String name, String token, GroovyLocalEngine engine) {
        super(token);
        this.name = name;
        this.engine = engine;
    }

    @Override
    public String getBotUsername() {
        return name;
    }

    @Override
    public void onUpdateReceived(Update update) {
        try {
            Message msg = update.getMessage();
            Integer date = msg.getDate();
            if (date < startDate.getTime()) {
                return;
            }
            User user = msg.getFrom();
            String text = msg.getText();
            GroovyRequest request = new GroovyRequest();
            request.setMarkdownSupported(true);
            request.setText(text);
            sendText(user.getId(), engine.process(request).getText(), msg.getMessageId());
        } catch (Exception e) {
            // Do nothing to be resilient
        }
    }

    public void sendText(Long who, String what, Integer messageId) {
        SendMessage sm = SendMessage.builder()
                //.parseMode("MarkdownV2")
                .replyToMessageId(messageId)
                .chatId(who.toString())
                .text(what).build();
        try {
            execute(sm);
        } catch (TelegramApiException e) {
            System.out.println(e.getMessage());
        }
    }
}