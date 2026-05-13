import java.awt.*;

class MyApps
{
    public static void main(String args[]) 
    {
        Frame f = new Frame();

        
        f.setTitle("MyApps");
        f.setSize(400, 400);
        f.setLayout(null);
        f.setVisible(true);

        
        Label l1 = new Label("Takashila University");
        l1.setBounds(120, 40, 200, 30);
        f.add(l1);

        Label l2 = new Label("TN");
        l2.setBounds(180, 70, 100, 30);
        f.add(l2);

        Label l3 = new Label("Application Form 2027");
        l3.setBounds(110, 100, 200, 30);
        f.add(l3);

        Label l4 = new Label("Application No:");
        l4.setBounds(50, 150, 120, 30);
        f.add(l4);

        
        TextField t1 = new TextField();
        t1.setBounds(180, 150, 150, 30);
        f.add(t1);

        Label l5 = new Label("Name:");
        l5.setBounds(50, 200, 120, 30);
        f.add(l5);

        TextField t2 = new TextField();
        t2.setBounds(180, 200, 150, 30);
        f.add(t2);

        Label l6 = new Label("Course:");
        l6.setBounds(50, 250, 120, 30);
        f.add(l6);

        TextField t3 = new TextField();
        t3.setBounds(180, 250, 150, 30);
        f.add(t3);

        
        Button b1 = new Button("Save");
        b1.setBounds(150, 300, 100, 30);
        f.add(b1);
    }
}