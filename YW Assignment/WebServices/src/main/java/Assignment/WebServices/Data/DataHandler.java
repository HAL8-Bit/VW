package Assignment.WebServices.Data;

import java.util.*;



import Assignment.WebServices.Lesson.Lesson;
import Assignment.WebServices.Student.Student;
import Assignment.WebServices.Tutor.Tutor;
import org.springframework.stereotype.Component;



@Component
public class DataHandler implements DataHandlerInterface
{

    public DataHandler()
    {

    }

    private ArrayList<Tutor> Tutors = new ArrayList<>();

    private ArrayList<Student> Students = new ArrayList<>();

    private Map<Lesson, Map.Entry<Student, Tutor>> LessonBLock = new HashMap<Lesson, Map.Entry<Student, Tutor>>();


    public void addTutor(Tutor tutor)
    {
        Tutors.add(tutor);
    }

    public void addStudent(Student student)
    {
        Students.add(student);
    }

    public void  addLesson(Lesson lesson, Student student, Tutor tutor)
    {
        LessonBLock.put(lesson, Map.entry(student, tutor));
    }

    //public Tutor getTutor(Lesson lesson, Student student)
    //{

       //HashMap<Student, Tutor> StuTut = (HashMap<Student, Tutor>) LessonBLock.get(lesson);

       //for ( Student s : StuTut.keySet())
       //{
       //    if (student.equals(s))
        //   {
        //       return StuTut.get(s);
       //    }
       //}

    //    Map.Entry<Student, Tutor> entry = LessonBLock.get(lesson);

    //    return entry.getValue();
    //}

    public void removeLesson(Lesson lesson, Student student, Tutor tutor)
    {
        LessonBLock.remove(lesson, Map.entry(student, tutor));
    }

    public boolean isLessonAvailable(Student student, Tutor tutor, Lesson lessonTime)
    {
        if((lessonTime.getDayOfWeek() <=5  && (lessonTime.getHour() <16 || lessonTime.getHour() >20 ))   || (lessonTime.getDayOfWeek() == 6 && (lessonTime.getHour() <9 || lessonTime.getHour() >20 ))        )
        {
            return  false;
        }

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
                else if (j.getValue().equals(tutor) && i.equals(lessonTime))
                {
                    return false;
                }

            }
        }
        return true;
    }

    public HashMap<String, Integer> ListTutors(String instrumentName, int grade)
    {
        HashMap<String,Integer> validTutors = new HashMap<>();


        if (Tutors.isEmpty())
        {
            validTutors.put("No tutors available",0);

        }
        else
        {
            for (int i = 0; i < Tutors.size(); i++)
            {
                System.out.println(4);
                Tutor tempTutor = Tutors.get(i);
                HashMap<String, Integer> temp = tempTutor.getInstrumentGrade();
                if (temp.containsKey(instrumentName) && (temp.containsValue(grade) || temp.containsValue(0)))
                {
                    validTutors.put(tempTutor.getName(), tempTutor.getIdNum());
                }
            }
            if (validTutors.isEmpty())
            {
                validTutors.put("No tutors available", 0);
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

    public HashMap<Lesson, Tutor> viewLessonsStudent(Student student)
    {
        HashMap<Lesson, Tutor> returnedLessons = new HashMap<>();

        for (Lesson l : LessonBLock.keySet())
        {
            for(Map.Entry j: (LessonBLock.values()))
            {
                if (j.getKey().equals(student))
                {
                    returnedLessons.put(l, (Tutor) j.getValue());
                }
            }
        }
        return returnedLessons;
    }



    public HashMap<Lesson, Student> viewLessonsTutor(Tutor tutor)
    {
        HashMap<Lesson, Student> returnedLessons = new HashMap<>();

        for (Lesson l : LessonBLock.keySet())
        {
            for(Map.Entry j: (LessonBLock.values()))
            {
                if (j.getValue().equals(tutor))
                {
                    returnedLessons.put(l, (Student) j.getKey());
                }
            }
        }
        return returnedLessons;
    }

    public ArrayList<Tutor> getTutorsList()
    {
        return Tutors;
    }

    public ArrayList<Student> getStudentsList()
    {
        return Students;
    }
}
