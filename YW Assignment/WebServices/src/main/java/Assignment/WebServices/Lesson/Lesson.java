package Assignment.WebServices.Lesson;

import java.time.LocalDateTime;

public class Lesson
{
    private LocalDateTime date;

    public void newLesson(LocalDateTime lDate)
    {
        date = lDate;
    }

    public LocalDateTime getDate()
    {
        return date;
    }
}







