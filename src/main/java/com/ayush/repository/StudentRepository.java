	package com.ayush.repository;
	
	import org.springframework.data.jpa.repository.JpaRepository;
	
	import com.ayush.entity.Student;
	import java.util.List;
	
	
	public interface StudentRepository extends JpaRepository<Student,Integer> {
		boolean existsByEmail(String email);
		Student findByEmail(String email);
		Student	 findBySid(Integer sid);
		List<Student> findByIsActiveTrue();
	
	}
