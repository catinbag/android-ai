package org.demo.ai.core.model;

/** Title and description text shown on the demo screen. Immutable. */
public final class MovieDescription {
    private final String title;
    private final String text;

    public MovieDescription(String title, String text) {
        this.title = title;
        this.text = text;
    }

    public String getTitle() {
        return title;
    }

    public String getText() {
        return text;
    }

    /** ArrayAdapter shows the result of toString(), so it must be the title. */
    @Override
    public String toString() {
        return title;
    }
}
