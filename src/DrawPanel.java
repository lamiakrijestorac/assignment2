import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.*;
import javax.imageio.ImageIO;
import javax.swing.*;

// This panel represents the animated part of the view with the car images.

public class DrawPanel extends JPanel implements ModelObserver
{
    private ReadableCarModel readableCarModel;


    // Initializes the panel and reads the images
    public DrawPanel(int x, int y, ReadableCarModel readableCarModel)
    {
        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);
        this.readableCarModel = readableCarModel;
        this.readableCarModel.addObserver(this);
    }

    // This method is called each time the panel updates/refreshes/repaints itself
    // TODO: Change to suit your needs.
    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        for (ReadableCar readableCar :  this.readableCarModel.getCars())
        {
            try
            {
                BufferedImage image = ImageIO.read(DrawPanel.class.getResourceAsStream(readableCar.getImagePath()));
                g.drawImage(image, readableCar.getX(), readableCar.getY(), null);
            }
            catch (IOException ex)
            {
                ex.printStackTrace();
            }
        }
    }

    @Override
    public void modelUpdated()
    {
    repaint();
    }
}
