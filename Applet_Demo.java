import java.applet.Applet;
import java.awt.*;

public class Applet_Demo extends Applet
{
    public void paint(Graphics g)
    {
        g.setColor(Color.RED);
        g.drawRect(100, 100, 400, 100);
    }
}