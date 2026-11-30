package Assignment.WebServices.Tutor;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.time.LocalDateTime;

public class Tutor
{


    private static String name;
    private static String idNum;
    private HashMap<String, Integer> InstrumentGrade =  new HashMap<>();
    private List<LocalDateTime> blockedTimes = new ArrayList<>();


    public Tutor(String newName, String newId)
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

    public void setBlockedTimes( LocalDateTime tiToBl)
    {
        blockedTimes.add(tiToBl);
    }

    public void unBlockTimes(LocalDateTime tiToUnbl)
    {
        blockedTimes.remove(tiToUnbl);
    }

    public List<LocalDateTime> getBlockedTimes()
    {
        return blockedTimes;
    }

    public String getName()
    {
        return name;
    }
    public String getIdNum()
    {
        return idNum;
    }
}