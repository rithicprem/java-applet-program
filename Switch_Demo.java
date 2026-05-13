import java.io.*;

class Switch_Demo
{
    public static void main(String args[]) throws Exception
    {
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader br = new BufferedReader(isr);

        System.out.println("Switch_case");
        System.out.println("_________________");
        System.out.println("Enter the choice [0 to 9]");

        String s1 = br.readLine();
        int ch = Integer.parseInt(s1);

        System.out.println("Report");

        switch(ch)
        {
            case 0: System.out.println("Zero"); break;
            case 1: System.out.println("One"); break;
            case 2: System.out.println("Two"); break;
            case 3: System.out.println("Three"); break;
            case 4: System.out.println("Four"); break;
            case 5: System.out.println("Five"); break;
            case 6: System.out.println("Six"); break;
            case 7: System.out.println("Seven"); break;
            case 8: System.out.println("Eight"); break;
            case 9: System.out.println("Nine"); break;
                    }
    }
}