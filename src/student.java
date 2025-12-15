import java.util.Arrays;
import java.util.Scanner;

public class student extends person {
    private static int numcourses=10;
    private  String[] courses;
    private int[] grades;
    public  static int s=0;
   Scanner input=new Scanner(System.in);
     student(String name,String address)
     {
         super(name,address);

         grades=new int[numcourses];
         courses=new String[numcourses];
     }

    @Override
    public String toString() {
        return super.toString()+ "student{" +
                "numcourses=" + numcourses +
                ", courses=" + Arrays.toString(courses) +
                ", grades=" + Arrays.toString(grades) +
                '}';
    }
    public void AddCoursesGrade(String course,int grade)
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
                grades[s] = grade;
                courses[s] = course;
                s++;
            } else {
                System.out.println("your  max  limit courses " + numcourses + " is complet");
            }
        }


    }
    public void printCoursesAndGrade()
    {
        for (int i=0;i<s;i++)
        {
            System.out.println("Grade "+courses[i]+"="+grades[i]);
        }
    }
    public  double getAvarageGrate()
    {
        double sum=0;

        for (int i = 0; i < s; i++) {
            sum+=grades[i];
        }

        return  (double) (sum / s) ;

    }
}
