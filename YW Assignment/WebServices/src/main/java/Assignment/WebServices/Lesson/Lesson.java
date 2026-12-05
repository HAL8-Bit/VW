package Assignment.WebServices.Lesson;


public class Lesson
{


    private int dayOfWeek;
    private int hour;
    private int isHalfPast;


    public Lesson(int newDay, int newHour, int newHalfPast)
    {
        dayOfWeek = newDay;
        hour = newHour;
        isHalfPast = newHalfPast;
    }

    public int getDayOfWeek()
    {
        return dayOfWeek;
    }

    public int getHour()
    {
        return hour;
    }

    public int getHalfPast()
    {
        return isHalfPast;
    }


}







