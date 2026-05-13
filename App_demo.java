import java.awt.*;

class App_Demo
{
    public static void main(String args[])
    {
        
        Frame f = new Frame("Date of Birth Selection");

        
        f.setSize(400, 200);
        f.setLayout(new FlowLayout());

        
        Label l1 = new Label("Date of Birth:");
        f.add(l1);

        
        Choice c1 = new Choice();
        c1.add("January");
        c1.add("February");
        c1.add("March");
        c1.add("April");
        c1.add("May");
        c1.add("June");
        c1.add("July");
        c1.add("August");
        c1.add("September");
        c1.add("October");
        c1.add("November");
        c1.add("December");
        f.add(c1);

        
        Choice c2 = new Choice();
        for(int i = 1; i <= 31; i++)
        {
            c2.add("" + i);
        }
        f.add(c2);

        
        Choice c3 = new Choice();
        for(int i = 2000; i <= 2024; i++)
        {
            c3.add("" + i);
        }
        f.add(c3);

        f.setVisible(true);
    }
}