package domain;

public final class AudioMedia extends PlayableElement implements VolumeAdjustable{
    private int volume; // [1..10]


    public AudioMedia(String title, int duration, int volume) {
        super(title, duration);
        if (volume < 1 || volume > 10) {
            throw new IllegalArgumentException("volume must be in [1..10]");
        }
        this.volume = volume;
    }


    @Override
    public void play() {
        final String line = getTitle() + "!".repeat(volume);
        for (int i = 0; i < getDuration(); i++) {
            System.out.println(line);
        }
    }


    @Override
    public void volumeUp() {
        if (volume < 10) volume++;
    }


    @Override
    public void volumeDown() {
        if (volume > 1) volume--;
    }


    @Override
    public int getVolume() { return volume; }


    @Override
    public void execute() { play(); }
}
