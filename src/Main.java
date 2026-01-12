import domain.AudioMedia;
import domain.ImageMedia;
import domain.MediaElement;
import domain.VideoMedia;
import io.ConsoleIO;

public class Main {
    public static void main(String[] args) {
        ConsoleIO io = new ConsoleIO();
        MediaElement[] elements = new MediaElement[5];

        // creation
        for (int i = 0; i < elements.length; i++) {
            System.out.println("\nCreate element #" + (i + 1));
            System.out.println("1) Image");
            System.out.println("2) Audio");
            System.out.println("3) Video");

            int type = io.readIntInRange("Type", 1, 3);
            String title = io.readNonEmptyString("Title: ");

            if (type == 1) {
                int brightness = io.readIntInRange("Brightness", 1, 10);
                elements[i] = new ImageMedia(title, brightness);

            } else if (type == 2) {
                int duration = io.readIntInRange("Duration", 1, 10);
                int volume = io.readIntInRange("Volume", 1, 10);
                elements[i] = new AudioMedia(title, duration, volume);

            } else { // type == 3
                int duration = io.readIntInRange("Duration", 1, 10);
                int volume = io.readIntInRange("Volume", 1, 10);
                int brightness = io.readIntInRange("Brightness", 1, 10);
                elements[i] = new VideoMedia(title, duration, volume, brightness);
            }
        }

        // execution loop
        while (true) {
            int choice = io.readIntInRange("\nExecute element (1-5) or 0 to exit", 0, 5);
            if (choice == 0) break;
            elements[choice - 1].execute();
        }

        System.out.println("Bye!");
    }
}
