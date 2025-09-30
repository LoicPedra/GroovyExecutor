package fr.loicp.groovyexecutor.engine;

public class GroovyRequest {

    private String text;

    private boolean markdownSupported = false;

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public boolean isMarkdownSupported() {
        return markdownSupported;
    }

    public void setMarkdownSupported(boolean markdownSupported) {
        this.markdownSupported = markdownSupported;
    }
}
