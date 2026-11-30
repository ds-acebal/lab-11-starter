package es.uniovi.eii.ds.editor.model;

public class Document {

    private StringBuilder text = new StringBuilder();

    public String getText() {
        return text.toString();
    }

    public void setText(String text) {
        this.text = new StringBuilder(text);
    }

    public void insert(String content) {
        if (!text.isEmpty())
            text.append(" ");

        text.append(content);
    }

    public void delete() {
        while (!text.isEmpty() && Character.isWhitespace(text.charAt(text.length() - 1)))
            text.setLength(text.length() - 1);

        int index = text.lastIndexOf(" ");
        text.setLength(index == -1 ? 0 : index);
    }

    public void replace(String find, String replacement) {
        text = new StringBuilder(text.toString().replace(find, replacement));
    }
}