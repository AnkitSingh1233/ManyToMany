package in.nareshit.ankit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.nareshit.ankit.entity.Student;

public interface StudentRepo extends JpaRepository<Student,Long>{

}
