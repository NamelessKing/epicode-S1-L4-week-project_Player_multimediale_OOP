package domain;

public abstract class PlayableElement extends MediaElement implements Playable {
    private final int duration; // [1..10]


    protected PlayableElement(String title, int duration) {
        super(title);
        if (duration < 1 || duration > 10) {
            throw new IllegalArgumentException("duration must be in [1..10]");
        }
        this.duration = duration;
    }


    @Override
    public int getDuration() { return duration; }
}
