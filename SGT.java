import java.util.*;
public class SGT
{
    private String name;
    private double grade;
    public SGT(String name,double grade)
    {
        this.name = name;
        this.grade = grade;
    }
    public String getName()
    {
        return name;
    }
    public double getGrade()
    {
        return grade;
    }    
    public void print()
    {
        System.out.println("Name : " +name);
        System.out.println("Grade : " +grade);
    }
    static Scanner s = new Scanner(System.in);
    static List<SGT> l = new ArrayList<>();
    public static void main(String[] args) 
    {
        System.out.println(" ----- Student Grade Tracker ----- ");
        System.out.println(" 1. Add Student");
        System.out.println(" 2. Display All Students");
        System.out.println(" 3. Calculate Average");
        System.out.println(" 4. Find Lowest Grade");
        System.out.println(" 5. Find Highest Grade");
        System.out.println(" 6. Exit the Program");
        int choice;
        do
        {
            choice = s.nextInt();
            switch(choice)
            {
                case 1:
                    addStudent();
                    break;
                case 2:
                    display();
                    break;
                case 3:
                    CalculateAverage();
                    break;
                case 4:
                    LowestGrade();
                    break;
                case 5:
                    HighestGrade();
                    break;
                case 6:
                    System.out.println("Exiting the program..............");
                    break;
                default:
                    System.out.println("Invalid Input");
            }

        }while(choice!=6);
    }
    public static void addStudent()
    {
        s.nextLine();
        System.out.print("Enter Student Name : ");
        String name = s.nextLine();
        System.out.print("Enter Student Grade : ");
        double grade = s.nextDouble();
        l.add(new SGT(name,grade));
        System.out.println("Student Added Successfully...");
    }
    public static void display()
    {
        if(l.isEmpty())
        {
            System.out.println("*****  NO student yet to display  *****");
        }
        else
        {
            for(SGT i:l)
            {
                i.print();
            }
        }
    }
    public static void CalculateAverage()
    {
        if(l.isEmpty())
        {
            System.out.println("*****  No Studnets to Calculate Average");
        }
        else
        {
            double average;
            double sum=0;
            for(SGT i:l)
            {
                sum=sum+i.getGrade();
            }
            average = sum / l.size();
            System.out.printf("Average Grade : %.2f\n",average);
        }
    }
    public static void LowestGrade()
    {
        if(l.isEmpty())
        {
            System.out.println("*****  No Students to find lowest grade");
        }
        else
        {
            SGT lowest = l.get(0);
            for(SGT i:l)
            {
                if(i.getGrade()<lowest.getGrade())
                {
                    lowest = i;
                }
                else
                {

                }
            }
            System.out.println(" ----- Lowest Grade -----");
            lowest.print();
        }
    }
    public static void HighestGrade()
    {
        if(l.isEmpty())
        {
            System.out.println("***** No Students to find highest grade *****");
        }
        else
        {
            SGT highest = l.get(0);
            for(SGT i:l)
            {
                if(i.getGrade()>highest.getGrade())
                {
                    highest = i;
                }
                else
                {

                }
            }
            System.out.println(" ----- Highest Grade -----");
            highest.print();
        }
    }

}
