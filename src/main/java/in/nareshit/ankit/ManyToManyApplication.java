package in.nareshit.ankit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import in.nareshit.ankit.service.StudentService;

@SpringBootApplication
public class ManyToManyApplication {

	public static void main(String[] args) {
		
		ConfigurableApplicationContext cx = SpringApplication.run(ManyToManyApplication.class, args);
	               StudentService stService = cx.getBean(StudentService.class);
	             stService.saveStudent();
	
	
	}

}
