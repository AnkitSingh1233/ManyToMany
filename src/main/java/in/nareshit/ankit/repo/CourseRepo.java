package in.nareshit.ankit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nareshit.ankit.entity.Course;

public interface CourseRepo extends JpaRepository<Course,Long> {

}
