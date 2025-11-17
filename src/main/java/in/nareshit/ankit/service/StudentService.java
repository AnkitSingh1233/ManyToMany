package in.nareshit.ankit.service;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.nareshit.ankit.entity.Course;
import in.nareshit.ankit.entity.Student;
import in.nareshit.ankit.repo.CourseRepo;
import in.nareshit.ankit.repo.StudentRepo;

@Service
public class StudentService implements IStudentService{

	@Autowired
	private CourseRepo courseRepo; 
	
	@Autowired
	private StudentRepo studentRepo; 

@Override
public void saveStudent() {

	Student st=new Student();
	st.setName("Ankit");
	studentRepo.save(st);
	
	
	Course cs1=new Course();
	cs1.setCourseName("Math");
	
	Course cs2=new Course();
	cs2.setCourseName("Computer");
	
	
	Set<Course> courses=new HashSet<>();
     courses.add(cs1);
     courses.add(cs2);
     st.setCourse(courses);
     
 	studentRepo.save(st);
	
	
	
	
	
}
}
