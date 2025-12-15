import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class teacher extends person {
    private static int  numcourses=5;
    private String[]courses;
    private static int s=0;
    Scanner input=new Scanner(System.in);
    teacher(String name,String address)
    {
        super(name,address);
        courses=new String[numcourses];
    }

    public void AddCourses(String course)
    {

        boolean flag=true;
        for (int i = 0; i <s ; i++) {
            if(course.equals(courses[i]))
            {
                flag=false;
                System.out.println("the courses your added before");
                break;
            }

        }
        if(flag) {
            if (s < numcourses) {
                courses[s] = course;
                s++;
            } else {
                System.out.println("your  max  limit courses " + numcourses + " is complet");
            }
        }


    }
    public boolean RemoveCourse(String course)
    {

        for (int i = 0; i < s; i++) {

            if(course.equals(courses[i]))
            {
               for(int j=i;j<s;j++)
               {
                   courses[j]=courses[j+1];
               }
                courses[s-1]=null;
                s--;
                return true;
            }
        }
        return  false;

    }

    public void printCourses()
    {
        for (int i=0;i<s;i++)
        {
            System.out.println("course "+(i+1)+courses[i]);
        }
    }
}
