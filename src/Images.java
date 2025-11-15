import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.File;

public class Images {
    private String imagePath;
    private BufferedImage image;

    Images(String imagePath) {
        this.imagePath = imagePath;
        try {
            this.image = ImageIO.read(new File(this.imagePath));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String getImagePath() {
        return this.imagePath;
    }

    public BufferedImage getBufferedImage() {
        return this.image;
    }
}