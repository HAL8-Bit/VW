package Assignment.WebServices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



import Assignment.WebServices.Student.Student;
import Assignment.WebServices.Tutor.Tutor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.URL;

@SpringBootApplication
public class WebServicesApplication {

	public static void main(String[] args) throws MalformedURLException {
		SpringApplication.run(WebServicesApplication.class, args);

		Tutor TestTutor = new Tutor("TEST_TUTOR", "0000");
		TestTutor.addInstrumentGrade("Piano", 4);
		TestTutor.addInstrumentGrade("Violin", 3);

		URL url = new URL("https://pmaier.eu.pythonanywhere.com/plt/random-matric");

		try (BufferedReader reader = new BufferedReader(new InputStreamReader(url.openStream(),"UTF-8")))
		{
			for (String line;(line = reader.readLine()) != null;)
				 {
					 System.out.println();
				 }
        }
		catch (IOException e)
		{
            throw new RuntimeException(e);
        }


    }

}
