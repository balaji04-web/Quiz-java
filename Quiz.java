import java.io.*;
import java.lang.*;
import java.util.*;
class Question
{
    Question()
    {
    Scanner sc = new Scanner(System.in);
    Random r = new Random();
        String a="What is Java ???";
        String b="What is C ???";
        String c="Array Types ???";
        String d="Java is pure oops concepts ???";
        String e="C contains oops concepts ???";
        String ques[]={a,b,c,d,e};
        int ans=0,count=1,mark=0;
        while(count<11)
        {
       String Q=ques[r.nextInt(ques.length)];
    System.out.println(" "+count+")"+Q);
        if(Q.equals("What is Java ???"))
        {
            System.out.println("\nChoose the Option\n 1.Oops \n 2.procedural");
            ans=sc.nextInt();
            if(ans==1)
            {
                System.out.println("\nPass\n");
                mark++;
                count++;
            }
            else
            {
                System.out.println("\nFail\n");
                count++;
            }
        }
            else if(Q.equals("Array Types ???"))
            {
            System.out.println("\nChoose the Option\n 1.3 \n 2.2");
            ans=sc.nextInt();
            if(ans==1)
            {
                System.out.println("\nPass\n");
                mark++;
                count++;
            }
            else
            {
                System.out.println("\nFail\n");
                count++;
            }
        }
            else if(Q.equals("Java is pure oops concepts ???"))
            {
            System.out.println("\nChoose the Option\n 1.No \n 2.Yes");
            ans=sc.nextInt();
            if(ans==1)
            {
                System.out.println("\nPass\n");
                mark++;
                count++;
            }
            else
            {
                System.out.println("\nFail\n");
                count++;
            }
        }
            else if(Q.equals("C contains oops concepts ???"))
            {
            System.out.println("\nChoose the Option\n 1.No \n 2.Yes");
            ans=sc.nextInt();
            if(ans==1)
            {
                System.out.println("\nPass\n");
                mark++;
                count++;
            }
            else
            {
                System.out.println("\nFail\n");
                count++;
            }
        }
        else
        {
            System.out.println("\nChoose the Option\n 1.Oops \n 2.procedural");
            ans=sc.nextInt();
            if(ans==2)
            {
                System.out.println("\nPass\n");
                mark++;
                count++;
            }
            else
            {
                System.out.println("\nFail\n");
                count++;
            }
        }
        }
        if(count==11)
        {
            System.out.println("\t Total Marks : "+mark+"/"+--count);
        }
    }
}
public class Quiz extends Thread
{
    public static void main(String args[])
    {
        try
        {
        System.out.println("Keep it mind you must give input as only (1 or 2) if you gave other input you will loss the mark mind it....\n");
        Thread.sleep(5000);
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
        Question q=new Question();
        
    }
}