package domain;

public final class ImageMedia extends MediaElement implements BrightnessAdjustable {
    private int brightness; // [1..10]


    public ImageMedia(String title, int brightness) {
        super(title);
        if (brightness < 1 || brightness > 10) {
            throw new IllegalArgumentException("brightness must be in [1..10]");
        }
        this.brightness = brightness;
    }


    public void show() {
        System.out.println(getTitle() + "*".repeat(brightness));
    }


    @Override
    public void brightnessUp() {
        if (brightness < 10) brightness++;
    }


    @Override
    public void brightnessDown() {
        if (brightness > 1) brightness--;
    }


    @Override
    public int getBrightness() { return brightness; }


    @Override
    public void execute() { show(); }
}
