package domain;

public final class VideoMedia extends PlayableElement implements VolumeAdjustable, BrightnessAdjustable {
    private int volume; // [1..10]
    private int brightness; // [1..10]


    public VideoMedia(String title, int duration, int volume, int brightness) {
        super(title, duration);
        if (volume < 1 || volume > 10) {
            throw new IllegalArgumentException("volume must be in [1..10]");
        }
        if (brightness < 1 || brightness > 10) {
            throw new IllegalArgumentException("brightness must be in [1..10]");
        }
        this.volume = volume;
        this.brightness = brightness;
    }


    @Override
    public void play() {
        final String suffix = "!".repeat(volume) + "*".repeat(brightness);
        for (int i = 0; i < getDuration(); i++) {
            System.out.println(getTitle() + suffix);
        }
    }


    // VolumeAdjustable
    @Override public void volumeUp() { if (volume < 10) volume++; }
    @Override public void volumeDown() { if (volume > 1) volume--; }
    @Override public int getVolume() { return volume; }


    // BrightnessAdjustable
    @Override public void brightnessUp() { if (brightness < 10) brightness++; }
    @Override public void brightnessDown() { if (brightness > 1) brightness--; }
    @Override public int getBrightness() { return brightness; }


    @Override
    public void execute() { play(); }
}
