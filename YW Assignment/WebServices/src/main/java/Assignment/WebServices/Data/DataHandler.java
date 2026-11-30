package Assignment.WebServices.Data;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.time.LocalDateTime;

import Assignment.WebServices.Lesson.Lesson;
import Assignment.WebServices.Student.Student;
import Assignment.WebServices.Tutor.Tutor;
//import org.springframework.sterotype.Component;


//@Component
public class DataHandler implements DataHandlerInterface
{
    private ArrayList<Tutor> Tutors = new ArrayList<>();

    private Map<Lesson, Map.Entry<Student, Tutor>> LessonBLock = new HashMap<Lesson, Map.Entry<Student, Tutor>>();


    public void addTutor(Tutor tutor)
    {
        Tutors.add(tutor);
    }

    public void  addLesson(Lesson lesson, Student student, Tutor tutor)
    {
        LessonBLock.put(lesson, Map.entry(student, tutor));
    }

    public boolean isLessonAvailable(Student student, Tutor tutor, LocalDateTime lessonTime)
    {

        if (student.getAge() < 16 && (lessonTime.getHour() > 18))
        {
            return false;
        }


        if (tutor.getBlockedTimes().contains(lessonTime))
        {
            return false;
        }

        for (Lesson i : LessonBLock.keySet())
        {
            for (Map.Entry j: (LessonBLock.values()))
            {
                if (j.getKey().equals(student))
                {
                    return false;
                }
                else if (j.getValue().equals(tutor) && i.getDate().equals(lessonTime))
                {
                    return false;
                }

            }
        }
        return true;
    }

    public List<String> ListTutors(String instrumentName, int grade)
    {
        List<String> validTutors = new ArrayList<>();

        if (Tutors.isEmpty())
        {
            //return error
        }
        else
        {
            for (int i = 0; i <= Tutors.size(); i++)
            {
                Tutor tempTutor = Tutors.get(i);
                HashMap<> temp = tempTutor.getInstrumentGrade();
                if (temp.containsKey(instrumentName) && (temp.containsValue(grade) || temp.containsValue(0)))
                {
                    validTutors.add(tempTutor.getName());
                }
            }
        }
        return validTutors;
    }


    public boolean ValidTutor(Tutor tutor, String instrument, int grade)
    {
        HashMap<String, Integer> temp = tutor.getInstrumentGrade();
        if (temp.containsKey(instrument) && (temp.containsValue(grade) || temp.containsValue(0)))
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
