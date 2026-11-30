package Assignment.WebServices.Student;

import java.util.HashMap;

public class Student
{

    private static String name;
    private static int matric;
    private HashMap<String, Integer> instruments =  new HashMap<>();
    private int age;



    public void addInstrumentGrade(String instrumentName, int grade)
    {
        instruments.put(instrumentName, grade);
    }

    public static int getMatric()
    {
        return matric;
    }

    public int getAge()
    {
        return age;
    }

    public HashMap<String, Integer> getInstruments()
    {
        return instruments;
    }

    public static String getName() {
        return name;
    }
}
