package fr.loicp.engine;

import groovy.lang.Binding;
import groovy.lang.GroovyShell;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class GroovyLocalEngine {

    private final static String SCRIPT_DIRECTORY = System.getProperty("user.dir") + File.separator + "scripts" + File.separator;
    private final static String DEFAULT_SCRIPT = "__DEFAULT_SCRIPT";
    private final Properties properties;

    public GroovyLocalEngine() {
        this.properties = new Properties();
        try (InputStream inputStream = Files.newInputStream(Path.of(SCRIPT_DIRECTORY, "aliases.properties"))) {
            this.properties.load(inputStream);
        } catch (IOException e) {
            System.err.println("Cannot read aliases file: " + e.getMessage());
        }

    }

    public final GroovyResponse process(GroovyRequest request) {
        return process(DEFAULT_SCRIPT, request);
    }

    public final GroovyResponse process(String scriptName, GroovyRequest request) {
        String alias = scriptName;

        Object aliasValue = properties.get(scriptName);
        if (aliasValue != null) {
            alias = (String) aliasValue;
        }

        String content;
        try {
            Path path = Path.of(SCRIPT_DIRECTORY + alias + ".groovy");
            content = Files.readString(path, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.err.println("Cannot read script file: " + e.getMessage());
            return new GroovyResponse("Cannot response to " + request.getText());
        }

        Binding binding = new Binding();
        binding.setProperty("request", request);
        GroovyShell shell = new GroovyShell(binding);
        Object value = shell.evaluate(content);

        if (value == null) {
            return new GroovyResponse("");
        }
        return (GroovyResponse) value;
    }

}
