
class Media {
    public void play() {
        System.out.println("Playing some media...");
    }
}

class Audio extends Media {
    public void playAudio() {
        System.out.println("Playing audio file");
    }
}

class Video extends Media {
    public void playVideo() {
        System.out.println("Playing video file");
    }
}

public class MediaTest {
    public static void main(String[] args) {

        Media m1 = new Audio();
        Media m2 = new Video();

        m1.play();
        m2.play();

        System.out.println("\n--- Downcasting ---");

        
        Audio a = (Audio) m1;
        a.playAudio();

        Video v = (Video) m2;
        v.playVideo();
    }
}
