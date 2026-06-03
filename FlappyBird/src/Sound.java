

import java.io.IOException;
import javax.sound.sampled.*;

public class Sound {

    public static void play(String path) {
        try {
            AudioInputStream audioStream =
            AudioSystem.getAudioInputStream(
                Sound.class.getResource("/" + path));

            Clip clip = AudioSystem.getClip();
            clip.open(audioStream);
            clip.start();

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        }
    }
}
