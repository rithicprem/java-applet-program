import java.awt.*;

class Course_Demo
{
    public static void main(String args[]) 
    {
        Frame f = new Frame();

        f.setSize(400, 300);
        f.setTitle("Course Selection");

        FlowLayout f1 = new FlowLayout();
        f.setLayout(f1);

        Label l1 = new Label("Select your courses");
        f.add(l1);

        Checkbox b1 = new Checkbox("BCA");
        f.add(b1);

        Checkbox b2 = new Checkbox("B.SC AI&DS");
        f.add(b2);

        Checkbox b3 = new Checkbox("B.SC AIML");
        f.add(b3);

        f.setVisible(true);
    }
}