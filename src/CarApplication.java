import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class CarApplication
{
    static void main()
{
    // Instance of this class

    int worldWidth = 800;
    int worldHeight = 560;
    CarModel model = new CarModel(worldWidth, worldHeight);          // full type
    CarController carController = new CarController(model);  // writer
    CarView view = new CarView("CarSim 1.0", worldWidth,worldHeight, carController, model);

    Dimension volvoSize = imageSize("pics/Volvo240.jpg");
    Dimension saabSize = imageSize("pics/Saab95.jpg");
    carController.addCar(new Volvo240(0,0, volvoSize.width, volvoSize.height,"pics/Volvo240.jpg"));
    carController.addCar(new Saab95(100, 0, saabSize.width, saabSize.height, "pics/Saab95.jpg"));

    // Start a new view and send a reference to the controller
    carController.startTimer();
}
private static Dimension imageSize(String path)
{
    try
    {
        BufferedImage image = ImageIO.read(CarApplication.class.getResourceAsStream(path));
        return new Dimension(image.getWidth(), image.getHeight());
    }
    catch (IOException ex)
    {
        ex.printStackTrace();
    }
    return new Dimension(0, 0);
}
}