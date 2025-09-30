package fr.loicp.groovyexecutor.engine;

public class GroovyResponse {

    private String text;

    public GroovyResponse(String text) {
        this.text = text;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}
