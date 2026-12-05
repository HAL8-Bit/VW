package Assignment.WebServices.Tutor;


import Assignment.WebServices.Lesson.Lesson;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.time.LocalDateTime;

public class Tutor
{


    private  String name;
    private  int idNum;
    private String password;
    private HashMap<String, Integer> InstrumentGrade =  new HashMap<>();
    private List<Lesson> blockedTimes = new ArrayList<>();


    public Tutor(String newName, int newId)
    {
        name = newName;
        idNum = newId;
    }

    public void addInstrumentGrade(String instrumentName, int grade)
    {
        InstrumentGrade.put(instrumentName, grade);
    }

    public HashMap<String, Integer> getInstrumentGrade()
    {
        return InstrumentGrade;
    }

    public void setBlockedTimes(Lesson tiToBl)
    {
        for (Lesson i : blockedTimes)
        {
            if (i == tiToBl )
            {

                break;
            }
        }
        blockedTimes.add(tiToBl);
    }

    public void unBlockTimes(Lesson tiToUnbl)
    {
        for (Lesson i : blockedTimes)
        {
            if (i == tiToUnbl)
            {
                break;
            }
        }
        blockedTimes.remove(tiToUnbl);
    }

    public List<Lesson> getBlockedTimes()
    {
        return blockedTimes;
    }

    public String getName()
    {
        return name;
    }
    public int getIdNum()
    {
        return idNum;
    }

    public String getPassword()
    {
        return password;
    }

    public  void setPassword(String nPassword)
    {
        password = nPassword;
    }
}