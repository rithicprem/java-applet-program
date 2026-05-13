import java.io.*;

class Table2
{
    public static void main(String args[]) throws IOException
{
        
    
   InputStreamReader isr = new InputStreamReader(System.in);
   BufferedReader br = new BufferedReader(isr);

   System.out.println("Table program");
   System.out.println("enter the totalno");
   String s1=br.readLine();
   int a=Integer.parseInt(s1);
   System.out.println(a+"th table");
   
   int i=1;
	while(i<=10)
	{
	 System.out.println(i+"x"+4+"="+(i*a));
	 i++;
	}
	}
	}