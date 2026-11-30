package Assignment.WebServices.Controller;


import Assignment.WebServices.Student.Student;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;

import java.util.Map;


@RestController
public class ServiceController {


    @GetMapping("https://pmaier.eu.pythonanywhere.com/plt/pupil/{MatricNum}")
    public Student getStudent(@PathVariable String MatricNum) {

        String url = "https://pmaier.eu.pythonanywhere.com/plt/pupil/" + MatricNum; //unsure if correct placment or usage.
        //JSON implementation for java
        RestTemplate restTemplate = new RestTemplate();


        JsonNode response = restTemplate.getForObject(url, JsonNode.class);

        ObjectMapper mapper = new ObjectMapper();

        return mapper.convertValue(response.get("pupil"), Student.class);

    }


    @GetMapping("/ADD/{}")
    public void addLesson(@PathVariable)
    {

    }

    @GetMapping("/List/{}")
    public void listTutor(@PathVariable)
    {

    }

    @GetMapping("/BLock/{}")
    public void blockLesson(@PathVariable)
    {

    }

    @GetMapping("/UnbLock/{}")
    public void unblockLesson(@PathVariable)
    {

    }

    @GetMapping("/Cancel/{}")
    public void cancelLesson(@PathVariable)
    {

    }

    @GetMapping("/View/{}")
    public void viewLesson(@PathVariable)
    {

    }
}

