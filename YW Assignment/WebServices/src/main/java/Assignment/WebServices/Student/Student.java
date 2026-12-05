package Assignment.WebServices.Student;

import java.util.HashMap;

public class Student
{

    private String name;
    private  int matric;
    private HashMap<String, Integer> instruments =  new HashMap<>();
    private int age;


    public Student(String newName, int matricNum)
    {
        name = newName;
        matric = matricNum;
    }


    public void addInstrumentGrade(String instrumentName, int grade)
    {
        instruments.put(instrumentName, grade);
    }

    public int getMatric()
    {
        return matric;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int newAge)
    {
        age = newAge;
    }

    public HashMap<String, Integer> getInstruments()
    {
        return instruments;
    }

    public String getName() {
        return name;
    }
}
