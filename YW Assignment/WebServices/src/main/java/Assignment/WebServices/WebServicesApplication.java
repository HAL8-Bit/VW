package Assignment.WebServices;

import Assignment.WebServices.Data.DataHandler;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



import Assignment.WebServices.Student.Student;
import Assignment.WebServices.Tutor.Tutor;
import org.springframework.context.annotation.Bean;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;

@SpringBootApplication
public class WebServicesApplication
{

	public static void main(String[] args)
	{
		SpringApplication.run(WebServicesApplication.class, args);
	}


		@Bean
		public CommandLineRunner initDB(DataHandler dH)
		{
			return (args) ->
			{
				Tutor TestTutor = new Tutor("TEST_TUTOR", 1000);
				TestTutor.addInstrumentGrade("Piano", 3);
				TestTutor.addInstrumentGrade("Piano", 4);
				TestTutor.addInstrumentGrade("Piano", 5);
				TestTutor.addInstrumentGrade("Piano", 6);
				TestTutor.addInstrumentGrade("Piano", 7);
				TestTutor.addInstrumentGrade("Violin", 3);
				TestTutor.addInstrumentGrade("Oboe", 0);
				TestTutor.setPassword("password");
				dH.addTutor(TestTutor);

				Student TestStudent1 = new Student("TEST_STUDENT1", 1000);
				TestStudent1.addInstrumentGrade("Piano", 3);
				TestStudent1.addInstrumentGrade("Violin", 4);
				TestStudent1.setAge(16);


				Student TestStudent2 = new Student("TEST_STUDENT2", 2000);
				TestStudent2.addInstrumentGrade("Piano", 7);
				TestStudent2.addInstrumentGrade("Oboe", 6);
				TestStudent2.setAge(18);

				dH.addStudent(TestStudent1);
				dH.addStudent(TestStudent2);



			};
		}



}

