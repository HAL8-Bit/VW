package Assignment.WebServices.Controller;


import Assignment.WebServices.Data.DataHandler;
import Assignment.WebServices.Lesson.Lesson;
import Assignment.WebServices.Student.Student;
import Assignment.WebServices.Tutor.Tutor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
public class ServiceController {

    private DataHandler dH;

    public ServiceController(DataHandler dH) {
        this.dH = dH;
    }

    Student tempStudent;
    Tutor tempTutor;

    @GetMapping("/ADD/{sName}/{matricNum}/{day}/{time}/{halfPast}/{tName}/{idNum}")
    public boolean addLesson(@PathVariable String sName, @PathVariable int matricNum, @PathVariable int day, @PathVariable int time, @PathVariable int halfPast, @PathVariable String tName, @PathVariable int idNum)
    {


        ArrayList<Student> tempList = dH.getStudentsList();

        ArrayList<Tutor> tutors = dH.getTutorsList();

        for (Student i :  tempList)
        {
            if (i.getMatric() == matricNum && i.getName().equals(sName))
            {
                tempStudent = i;
            }
        }


        for (Tutor i :  tutors)
        {
            if (i.getIdNum() == idNum && i.getName().equals(tName))
            {
                tempTutor = i;
            }
        }

        Lesson tempLesson = new Lesson(day, time, halfPast);


        if (dH.isLessonAvailable(tempStudent, tempTutor, tempLesson) == true)
        {
            dH.addLesson(tempLesson, tempStudent, tempTutor);
            return true;
        }
        else
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Invalid Tutor selection");
        }
    }


    @GetMapping("/LoginStudent/{name}/{matricNum}")
    public boolean loginStudent(@PathVariable String name, @PathVariable int matricNum) throws IOException
    {

        ArrayList<Student> tempList = dH.getStudentsList();
        for (Student i :  tempList)
        {
            System.out.println("Stored name: [" + i.getName() + "]");
            System.out.println("Requested name: [" + name + "]");

            System.out.println("Stored number: " + i.getMatric());
            System.out.println("Requested number: " + matricNum);

            System.out.println("Name matches: " + i.getName().equals(name));
            System.out.println("Number matches: " + (i.getMatric() == matricNum));
            if (i.getMatric() == matricNum && i.getName().equals(name))
            {

                    return true;
            }
        }
        return false;

    }


    @GetMapping("/LoginTutor/{name}/{idNum}/{password}")
    public boolean loginTutor(@PathVariable String name, @PathVariable int idNum, @PathVariable String password) throws IOException {

        ArrayList<Tutor> tempList = dH.getTutorsList();

        System.out.println("Tutor");

        for (Tutor i :  tempList)
        {

            System.out.println("Stored name: [" + i.getName() + "]");
            System.out.println("Requested name: [" + name + "]");

            System.out.println("Stored number: " + i.getIdNum());
            System.out.println("Requested number: " + idNum);

            System.out.println("Stored password: " + i.getPassword());
            System.out.println("Requested password: " + password);


            System.out.println("Name matches: " + i.getName().equals(name));
            System.out.println("Number matches: " + (i.getIdNum() == idNum));
            System.out.println("Number matches: " + (i.getPassword().equals(password)));

            if (i.getIdNum() == idNum && i.getName().equals(name) && i.getPassword().equals(password))
            {
                return true;
            }
        }
        return false;
    }

    @GetMapping("/List/{instrument}/{grade}")
    public HashMap<String, Integer> listTutor(@PathVariable String instrument, @PathVariable int grade)
    {
        HashMap<String, Integer> tutorList = dH.ListTutors(instrument, grade);

        if (tutorList.isEmpty() || tutorList.containsKey("No tutors available"))
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No Tutors found");
        }
        else
        {
            return tutorList;
        }

    }

    @GetMapping("/Block/{name}/{idNum}/{day}/{time}/{halfPast}")
    public boolean blockLesson(@PathVariable String name, @PathVariable int idNum, @PathVariable int day, @PathVariable int time, @PathVariable int halfPast)
    {
        ArrayList<Tutor> tutors = dH.getTutorsList();

        for (Tutor i :  tutors)
        {
            if (i.getIdNum() == idNum && i.getName().equals(name))
            {
                tempTutor = i;
            }
        }


        Lesson tempLesson = new Lesson(day, time, halfPast);

        if (tempTutor != null)
        {
            tempTutor.setBlockedTimes(tempLesson);
            return true;
        }
        return false;
    }

    @GetMapping("/Unblock/{name}/{idNum}/{day}/{time}/{halfPast}")
    public boolean unblockLesson(@PathVariable String name, @PathVariable int idNum, @PathVariable int day, @PathVariable int time, @PathVariable int halfPast)
    {
        ArrayList<Tutor> tutors = dH.getTutorsList();

        for (Tutor i :  tutors)
        {
            if (i.getIdNum() == idNum && i.getName().equals(name))
            {
                tempTutor = i;
            }
        }


        Lesson tempLesson = new Lesson(day, time, halfPast);

        if (tempTutor != null) {
            tempTutor.unBlockTimes(tempLesson);
            return true;
        }
        return false;
    }

    @GetMapping("/Cancel/{name}/{matricNum}/{day}/{time}/{halfPast}/{tName}/{tNum}")
    public boolean cancelLesson(@PathVariable String name, @PathVariable int matricNum, @PathVariable int day, @PathVariable int time, @PathVariable int halfPast, @PathVariable String tName, @PathVariable int tNum)
    {



        ArrayList<Student> tempList = dH.getStudentsList();
        Student tempStudent = null;

        for (Student i :  tempList)
        {
            if (i.getMatric() == matricNum && i.getName().equals(name))
            {
                tempStudent = i;
            }
        }

        Lesson tempLesson = new Lesson(day, time, halfPast);
        if (tempStudent != null)
        {
            Tutor cancelTutor = new Tutor(tName, tNum);
            dH.removeLesson(tempLesson, tempStudent, cancelTutor);
            return true;
        }
        return false;
    }

    @GetMapping("/ViewStudent/{name}/{matricNum}")
    public HashMap<List<Integer>, String> viewLessons(@PathVariable String name, @PathVariable int matricNum)
    {

        HashMap<List<Integer>, String> returnMap = new HashMap();
        Student sToView = null;
        ArrayList<Student> tempList = dH.getStudentsList();
        for (Student i :  tempList)
        {
            if (i.getMatric() == matricNum && i.getName().equals(name))
            {
                sToView = i;
            }
        }
        if (sToView == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Error in student record");
        }
        else
        {
            HashMap<Lesson, Tutor> lessonTutor = dH.viewLessonsStudent(sToView);
            for (Lesson i :  lessonTutor.keySet())
            {
                for (Tutor j: lessonTutor.values())
                {
                    List<Integer> Date = new ArrayList<>();
                    Date.add(i.getDayOfWeek());
                    Date.add(i.getHour());
                    Date.add(i.getHalfPast());
                    returnMap.put(Date, j.getName());
                }
            }
            return returnMap;
        }
    }

    @GetMapping("/ViewTutor/{name}/{idNum}")
    public HashMap<List<Integer>, String> viewLessonsTutor(@PathVariable String name, @PathVariable int idNum)
    {

        HashMap<List<Integer>, String> returnMap = new HashMap();
        Tutor tToView = null;
        ArrayList<Tutor> tempList = dH.getTutorsList();
        for (Tutor i :  tempList)
        {
            if (i.getIdNum() == idNum && i.getName().equals(name))
            {
                tToView = i;
            }
        }
        if (tToView == null)
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Error in Tutor record");
        }
        else
        {
            HashMap<Lesson, Student> lessonStudent =  dH.viewLessonsTutor(tToView);
            for (Lesson i :  lessonStudent.keySet())
            {
                for (Student j: lessonStudent.values())
                {
                    List<Integer> Date = new ArrayList<>();
                    Date.add(i.getDayOfWeek());
                    Date.add(i.getHour());
                    Date.add(i.getHalfPast());
                    returnMap.put(Date, j.getName());
                }
            }
           return returnMap;
        }
    }
}

