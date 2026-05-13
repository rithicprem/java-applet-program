import java.awt.*;

class Radio_Demo
{
    public static void main(String args[]) 
    {
        Frame f = new Frame("Radio Button Demo");

        
        FlowLayout f1 = new FlowLayout();
        f.setLayout(f1);

                
        Label l1 = new Label("Gender");
        f.add(l1);

        
        CheckboxGroup cg = new CheckboxGroup();

        
        Checkbox c1 = new Checkbox("Male", cg, true);
        Checkbox c2 = new Checkbox("Female", cg, false);

        
        f.add(c1);
        f.add(c2);

        
        f.setSize(300, 200);
        f.setVisible(true);
    }
}


        