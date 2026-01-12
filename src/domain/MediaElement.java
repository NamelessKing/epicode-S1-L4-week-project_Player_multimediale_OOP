package domain;

public abstract class MediaElement {
    private final String title;


    protected MediaElement(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("title must be non-empty");
        }
        this.title = title.trim();
    }


    public String getTitle() { return title; }


    public abstract void execute();
}
